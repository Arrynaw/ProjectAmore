package com.amoreproject.nihongozero.data

import android.content.Context
import android.content.SharedPreferences
import com.amoreproject.nihongozero.data.seed.QuotesAndDokkaiSeed
import com.amoreproject.nihongozero.data.seed.VocabSeedN4
import com.amoreproject.nihongozero.data.seed.VocabSeedN5
import com.amoreproject.nihongozero.model.DokkaiParagraph
import com.amoreproject.nihongozero.model.DokkaiStory
import com.amoreproject.nihongozero.model.StudioQuestion
import com.amoreproject.nihongozero.model.VocabItem
import org.json.JSONArray
import org.json.JSONObject

class StorageRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("nihongozero_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_MASTERED = "nihongostudio_mastered_ids"
        private const val KEY_CUSTOM_VOCAB = "nihongostudio_custom_vocab"
        private const val KEY_VOCAB_OVERRIDES = "nihongostudio_vocab_overrides"
        private const val KEY_QUESTION_STUDIO = "nihongozero_question_studio_v1"
        private const val KEY_DOKKAI_LIBRARY = "nihongozero_dokkai_library_v1"
    }

    val initialVocab: List<VocabItem> by lazy {
        VocabSeedN5.items + VocabSeedN4.items
    }

    fun loadMasteredIds(): Set<String> {
        val raw = prefs.getString(KEY_MASTERED, "[]") ?: "[]"
        return runCatching {
            val arr = JSONArray(raw)
            buildSet {
                for (i in 0 until arr.length()) add(arr.getString(i))
            }
        }.getOrDefault(emptySet())
    }

    fun saveMasteredIds(ids: Set<String>) {
        val arr = JSONArray().apply { ids.forEach { put(it) } }
        prefs.edit().putString(KEY_MASTERED, arr.toString()).apply()
    }

    fun loadVocabList(): List<VocabItem> {
        val custom = parseVocabArray(prefs.getString(KEY_CUSTOM_VOCAB, "[]") ?: "[]")
        val overrides = parseVocabArray(prefs.getString(KEY_VOCAB_OVERRIDES, "[]") ?: "[]")
            .associateBy { it.id }

        val mergedInitial = initialVocab.map { item ->
            val saved = overrides[item.id]
            if (saved != null) {
                saved.copy(exJp = item.exJp, exId = item.exId)
            } else {
                item
            }
        }
        return custom + mergedInitial
    }

    fun saveVocabChanges(allVocab: List<VocabItem>) {
        val initialById = initialVocab.associateBy { it.id }
        val customOnly = allVocab.filter { !initialById.containsKey(it.id) }
        val overrides = allVocab.filter { item ->
            val orig = initialById[item.id] ?: return@filter false
            item.level != orig.level ||
                item.category != orig.category ||
                item.kanji != orig.kanji ||
                item.kana != orig.kana ||
                item.romaji != orig.romaji ||
                item.meaning != orig.meaning ||
                item.exJp != orig.exJp ||
                item.exId != orig.exId
        }
        prefs.edit()
            .putString(KEY_CUSTOM_VOCAB, vocabListToJson(customOnly).toString())
            .putString(KEY_VOCAB_OVERRIDES, vocabListToJson(overrides).toString())
            .apply()
    }

    fun loadStudioQuestions(): List<StudioQuestion> {
        val raw = prefs.getString(KEY_QUESTION_STUDIO, "[]") ?: "[]"
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val cObj = o.optJSONObject("choices") ?: continue
                    val choices = mapOf(
                        "A" to cObj.optString("A"),
                        "B" to cObj.optString("B"),
                        "C" to cObj.optString("C"),
                        "D" to cObj.optString("D")
                    )
                    add(
                        StudioQuestion(
                            id = o.optString("id"),
                            level = if (o.optString("level") == "N4") "N4" else "N5",
                            mode = o.optString("mode").let {
                                if (it in listOf("particle", "correct", "combine")) it else "particle"
                            },
                            question = o.optString("question"),
                            choices = choices,
                            answer = o.optString("answer").let {
                                if (it in listOf("A", "B", "C", "D")) it else "A"
                            },
                            pattern = o.optString("pattern"),
                            explanation = o.optString("explanation"),
                            updatedAt = o.optString("updatedAt")
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveStudioQuestions(items: List<StudioQuestion>) {
        val arr = JSONArray()
        items.forEach { q ->
            val choices = JSONObject().apply {
                put("A", q.choices["A"] ?: "")
                put("B", q.choices["B"] ?: "")
                put("C", q.choices["C"] ?: "")
                put("D", q.choices["D"] ?: "")
            }
            arr.put(
                JSONObject().apply {
                    put("id", q.id)
                    put("level", q.level)
                    put("mode", q.mode)
                    put("question", q.question)
                    put("choices", choices)
                    put("answer", q.answer)
                    put("pattern", q.pattern)
                    put("explanation", q.explanation)
                    put("updatedAt", q.updatedAt)
                }
            )
        }
        prefs.edit().putString(KEY_QUESTION_STUDIO, arr.toString()).apply()
    }

    fun loadDokkaiStories(): List<DokkaiStory> {
        if (!prefs.contains(KEY_DOKKAI_LIBRARY)) {
            saveDokkaiStories(QuotesAndDokkaiSeed.dokkaiStories)
            return QuotesAndDokkaiSeed.dokkaiStories
        }
        val raw = prefs.getString(KEY_DOKKAI_LIBRARY, "[]") ?: "[]"
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val pArr = o.optJSONArray("paragraphs") ?: JSONArray()
                    val paragraphs = buildList {
                        for (j in 0 until pArr.length()) {
                            val po = pArr.optJSONObject(j) ?: continue
                            add(
                                DokkaiParagraph(
                                    text = po.optString("text"),
                                    translation = po.optString("translation")
                                )
                            )
                        }
                    }
                    add(
                        DokkaiStory(
                            id = o.optString("id"),
                            title = o.optString("title"),
                            level = o.optString("level", "Umum"),
                            genre = o.optString("genre"),
                            description = o.optString("description"),
                            paragraphs = paragraphs,
                            updatedAt = o.optString("updatedAt")
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveDokkaiStories(stories: List<DokkaiStory>) {
        val arr = JSONArray()
        stories.forEach { s ->
            val pArr = JSONArray().apply {
                s.paragraphs.forEach { p ->
                    put(
                        JSONObject().apply {
                            put("text", p.text)
                            put("translation", p.translation)
                        }
                    )
                }
            }
            arr.put(
                JSONObject().apply {
                    put("id", s.id)
                    put("title", s.title)
                    put("level", s.level)
                    put("genre", s.genre)
                    put("description", s.description)
                    put("paragraphs", pArr)
                    put("updatedAt", s.updatedAt)
                }
            )
        }
        prefs.edit().putString(KEY_DOKKAI_LIBRARY, arr.toString()).apply()
    }

    fun vocabListToJson(items: List<VocabItem>): JSONArray {
        return JSONArray().apply {
            items.forEach { item ->
                put(
                    JSONObject().apply {
                        put("id", item.id)
                        put("level", item.level)
                        put("category", item.category)
                        put("kanji", item.kanji)
                        put("kana", item.kana)
                        put("romaji", item.romaji)
                        put("meaning", item.meaning)
                        put("exJp", item.exJp)
                        put("exId", item.exId)
                    }
                )
            }
        }
    }

    private fun parseVocabArray(raw: String): List<VocabItem> {
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val kana = o.optString("kana").ifBlank { o.optString("furigana") }.trim()
                    val meaning = o.optString("meaning").ifBlank { o.optString("arti") }.trim()
                    if (kana.isBlank() || meaning.isBlank()) continue
                    add(
                        VocabItem(
                            id = o.optString("id").ifBlank { "custom_${System.currentTimeMillis()}_$i" },
                            level = if (o.optString("level").uppercase() == "N4") "N4" else "N5",
                            category = o.optString("category").ifBlank { o.optString("jenis", "Ungkapan") },
                            kanji = o.optString("kanji").ifBlank { kana },
                            kana = kana,
                            romaji = o.optString("romaji").ifBlank { kana },
                            meaning = meaning,
                            exJp = o.optString("exJp").ifBlank { o.optString("contoh_jp") },
                            exId = o.optString("exId").ifBlank { o.optString("contoh_id") }
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }
}
