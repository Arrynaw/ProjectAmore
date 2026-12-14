package com.amoreproject.nihongozero.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.amoreproject.nihongozero.audio.JapaneseTtsManager
import com.amoreproject.nihongozero.data.ExcelHelper
import com.amoreproject.nihongozero.data.GrammarQuizGenerator
import com.amoreproject.nihongozero.data.StorageRepository
import com.amoreproject.nihongozero.data.seed.GrammarSeedN4
import com.amoreproject.nihongozero.data.seed.GrammarSeedN5
import com.amoreproject.nihongozero.data.seed.KanaSeed
import com.amoreproject.nihongozero.data.seed.KanjiSeed
import com.amoreproject.nihongozero.data.seed.QuotesAndDokkaiSeed
import com.amoreproject.nihongozero.model.AppTab
import com.amoreproject.nihongozero.model.DokkaiParagraph
import com.amoreproject.nihongozero.model.DokkaiStory
import com.amoreproject.nihongozero.model.ExcelPreviewResult
import com.amoreproject.nihongozero.model.GrammarItem
import com.amoreproject.nihongozero.model.GrammarQuizAnswer
import com.amoreproject.nihongozero.model.GrammarQuizQuestion
import com.amoreproject.nihongozero.model.KanaChar
import com.amoreproject.nihongozero.model.KanaGroup
import com.amoreproject.nihongozero.model.KanaScript
import com.amoreproject.nihongozero.model.KanjiItem
import com.amoreproject.nihongozero.model.PracticeType
import com.amoreproject.nihongozero.model.StudioQuestion
import com.amoreproject.nihongozero.model.ToastMessage
import com.amoreproject.nihongozero.model.ToastType
import com.amoreproject.nihongozero.model.VocabItem
import com.amoreproject.nihongozero.model.VocabQuizAnswer
import com.amoreproject.nihongozero.model.VocabQuizDirection
import com.amoreproject.nihongozero.model.VocabQuizQuestion
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.io.InputStream
import java.io.OutputStream
import java.time.Instant

data class NihongoUiState(
    val showSplash: Boolean = true,
    val activeTab: AppTab = AppTab.HOME,
    val toast: ToastMessage? = null,

    // Home
    val quoteIndex: Int = 0,

    // Kana
    val kanaScript: KanaScript = KanaScript.HIRAGANA,
    val kanaGroup: KanaGroup = KanaGroup.SEION,
    val kanaQuizActive: Boolean = false,
    val kanaQuizScore: Int = 0,
    val kanaQuizTarget: KanaChar? = null,
    val kanaQuizOptions: List<String> = emptyList(),
    val kanaQuizFeedback: String = "",
    val kanaQuizFeedbackPositive: Boolean = true,

    // Vocab
    val vocabList: List<VocabItem> = emptyList(),
    val masteredIds: Set<String> = emptySet(),
    val vocabSearch: String = "",
    val vocabLevelFilter: String = "ALL",
    val vocabCategoryFilter: String = "ALL",
    val vocabStatusFilter: String = "ALL",
    val showAddVocabSheet: Boolean = false,
    val showImportExcelSheet: Boolean = false,
    val excelPreview: ExcelPreviewResult? = null,
    val excelFilename: String = "",
    val excelSkipDuplicates: Boolean = true,

    // Grammar & Kanji
    val grammarSearch: String = "",
    val grammarLevelFilter: String = "ALL",
    val kanjiSearch: String = "",
    val kanjiLevelFilter: String = "ALL",

    // Flashcard
    val fcDeckFilter: String = "ALL",
    val fcSelectedGroup: Int? = null,
    val fcDeck: List<VocabItem> = emptyList(),
    val fcIndex: Int = 0,
    val fcFlipped: Boolean = false,
    val fcShowFurigana: Boolean = true,
    val fcShowRomaji: Boolean = true,

    // Practice
    val practiceType: PracticeType = PracticeType.KOTOBA,
    val vqLevel: String = "N5",
    val vqDirection: VocabQuizDirection = VocabQuizDirection.JP_ID,
    val vqCount: Int = 10,
    val vqScreen: String = "SETUP", // SETUP, PLAY, RESULT
    val vqQuestions: List<VocabQuizQuestion> = emptyList(),
    val vqIndex: Int = 0,
    val vqScore: Int = 0,
    val vqAnswers: List<VocabQuizAnswer> = emptyList(),
    val vqShowFurigana: Boolean = false,
    val vqSelectedOption: Int? = null,

    val gqMode: String = "particle",
    val gqLevel: String = "N5",
    val gqCount: Int = 10,
    val gqScreen: String = "HOME", // HOME, PLAY, RESULT
    val gqQuestions: List<GrammarQuizQuestion> = emptyList(),
    val gqIndex: Int = 0,
    val gqScore: Int = 0,
    val gqAnswers: List<GrammarQuizAnswer> = emptyList(),
    val gqSelectedChunks: List<Int> = emptyList(),
    val gqChosenValue: String? = null,
    val gqFeedback: String = "Pilih satu jawaban. Soal berikutnya akan muncul otomatis.",

    // Dokkai
    val dokkaiStories: List<DokkaiStory> = emptyList(),
    val activeDokkaiStory: DokkaiStory? = null,
    val dokkaiShowFurigana: Boolean = true,
    val dokkaiShowTranslation: Boolean = false,

    // Data Studio
    val studioQuestions: List<StudioQuestion> = emptyList(),
    val studioFilterLevel: String = "ALL"
)

class NihongoViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = StorageRepository(application)
    private val tts = JapaneseTtsManager(application)

    val allGrammar: List<GrammarItem> = GrammarSeedN5.items + GrammarSeedN4.items
    val allKanji: List<KanjiItem> = KanjiSeed.n5 + KanjiSeed.n4
    val quotes = QuotesAndDokkaiSeed.quotes

    private val _uiState = MutableStateFlow(NihongoUiState())
    val uiState: StateFlow<NihongoUiState> = _uiState.asStateFlow()

    init {
        val vocab = repo.loadVocabList()
        val mastered = repo.loadMasteredIds()
        val studioQ = repo.loadStudioQuestions()
        val stories = repo.loadDokkaiStories()
        _uiState.update {
            it.copy(
                vocabList = vocab,
                masteredIds = mastered,
                studioQuestions = studioQ,
                dokkaiStories = stories
            )
        }
        viewModelScope.launch {
            delay(1100)
            _uiState.update { it.copy(showSplash = false) }
        }
    }

    override fun onCleared() {
        tts.shutdown()
        super.onCleared()
    }

    fun speak(text: String) {
        tts.speak(text) {
            showToast("Perangkat tidak mendukung TTS bahasa Jepang.", ToastType.WARNING)
        }
    }

    fun showToast(message: String, type: ToastType = ToastType.INFO) {
        val msg = ToastMessage(text = message, type = type)
        _uiState.update { it.copy(toast = msg) }
        viewModelScope.launch {
            delay(2400)
            if (_uiState.value.toast?.id == msg.id) {
                _uiState.update { it.copy(toast = null) }
            }
        }
    }

    fun switchTab(tab: AppTab) {
        _uiState.update {
            var next = it.copy(activeTab = tab)
            if (tab == AppTab.FLASHCARD) {
                next = next.copy(fcSelectedGroup = null, fcFlipped = false)
            }
            if (tab == AppTab.LATIHAN) {
                next = next.copy(vqScreen = "SETUP", vqQuestions = emptyList())
            }
            next
        }
    }

    // Handles system Back matching handleAndroidBack() in index.html
    fun handleBackPress(): Boolean {
        val s = _uiState.value
        if (s.showAddVocabSheet) {
            _uiState.update { it.copy(showAddVocabSheet = false) }
            return true
        }
        if (s.showImportExcelSheet) {
            _uiState.update { it.copy(showImportExcelSheet = false) }
            return true
        }
        if (s.activeTab == AppTab.FLASHCARD && s.fcSelectedGroup != null) {
            backToFlashcardGroups()
            return true
        }
        if (s.activeTab == AppTab.LATIHAN) {
            if (s.practiceType == PracticeType.KOTOBA && s.vqScreen != "SETUP") {
                resetVocabQuiz()
                return true
            }
            if (s.practiceType == PracticeType.BUNPOU && s.gqScreen != "HOME") {
                resetGrammarQuiz()
                return true
            }
            if (s.practiceType == PracticeType.DOKKAI && s.activeDokkaiStory != null) {
                closeDokkaiReader()
                return true
            }
        }
        if (s.activeTab != AppTab.HOME) {
            switchTab(AppTab.HOME)
            return true
        }
        return false // allow Activity exit
    }

    // ---- Quotes ----
    fun nextQuote() = _uiState.update { it.copy(quoteIndex = (it.quoteIndex + 1) % quotes.size) }
    fun prevQuote() = _uiState.update { it.copy(quoteIndex = (it.quoteIndex - 1 + quotes.size) % quotes.size) }
    fun randomQuote() = _uiState.update { s ->
        if (quotes.size <= 1) s
        else {
            var next = s.quoteIndex
            while (next == s.quoteIndex) next = quotes.indices.random()
            s.copy(quoteIndex = next)
        }
    }
    fun speakCurrentQuote() = speak(quotes[_uiState.value.quoteIndex].jp)

    // ---- Kana ----
    fun setKanaScript(script: KanaScript) {
        _uiState.update { it.copy(kanaScript = script) }
        if (_uiState.value.kanaQuizActive) generateKanaQuizQuestion()
    }

    fun setKanaGroup(group: KanaGroup) {
        _uiState.update { it.copy(kanaGroup = group) }
        if (_uiState.value.kanaQuizActive) generateKanaQuizQuestion()
    }

    fun kanaListFor(group: KanaGroup): List<KanaChar?> = when (group) {
        KanaGroup.SEION -> KanaSeed.seion
        KanaGroup.DAKUON -> KanaSeed.dakuon
        KanaGroup.YOON -> KanaSeed.yoon
    }

    fun toggleKanaQuiz() {
        val next = !_uiState.value.kanaQuizActive
        _uiState.update {
            it.copy(
                kanaQuizActive = next,
                kanaQuizScore = if (next) 0 else it.kanaQuizScore,
                kanaQuizFeedback = ""
            )
        }
        if (next) generateKanaQuizQuestion()
    }

    private fun generateKanaQuizQuestion() {
        val pool = kanaListFor(_uiState.value.kanaGroup).filterNotNull()
        if (pool.size < 4) return
        val target = pool.random()
        val options = linkedSetOf(target.romaji)
        while (options.size < 4) options.add(pool.random().romaji)
        _uiState.update {
            it.copy(
                kanaQuizTarget = target,
                kanaQuizOptions = options.shuffled(),
                kanaQuizFeedback = ""
            )
        }
    }

    fun answerKanaQuiz(selected: String) {
        val s = _uiState.value
        val target = s.kanaQuizTarget ?: return
        val ch = if (s.kanaScript == KanaScript.HIRAGANA) target.hiragana else target.katakana
        if (selected == target.romaji) {
            _uiState.update {
                it.copy(
                    kanaQuizScore = it.kanaQuizScore + 10,
                    kanaQuizFeedback = "Benar! $ch dibaca \"${target.romaji}\"",
                    kanaQuizFeedbackPositive = true
                )
            }
            speak(ch)
            viewModelScope.launch {
                delay(650)
                if (_uiState.value.kanaQuizActive) generateKanaQuizQuestion()
            }
        } else {
            _uiState.update {
                it.copy(
                    kanaQuizFeedback = "Kurang tepat, coba lagi!",
                    kanaQuizFeedbackPositive = false
                )
            }
        }
    }

    // ---- Vocab ----
    fun updateVocabSearch(q: String) = _uiState.update { it.copy(vocabSearch = q) }
    fun updateVocabLevel(v: String) = _uiState.update { it.copy(vocabLevelFilter = v) }
    fun updateVocabCat(v: String) = _uiState.update { it.copy(vocabCategoryFilter = v) }
    fun updateVocabStatus(v: String) = _uiState.update { it.copy(vocabStatusFilter = v) }

    fun toggleVocabMastered(id: String) {
        _uiState.update { s ->
            val next = s.masteredIds.toMutableSet()
            if (!next.add(id)) next.remove(id)
            repo.saveMasteredIds(next)
            s.copy(masteredIds = next)
        }
    }

    fun isCustomOrImported(id: String): Boolean =
        id.startsWith("custom_") || id.startsWith("xlsx_") || id.startsWith("json_")

    fun deleteCustomVocab(id: String) {
        _uiState.update { s ->
            val updated = s.vocabList.filterNot { it.id == id }
            val nextMastered = s.masteredIds - id
            repo.saveVocabChanges(updated)
            repo.saveMasteredIds(nextMastered)
            s.copy(vocabList = updated, masteredIds = nextMastered)
        }
        showToast("Kosakata dihapus.", ToastType.INFO)
    }

    fun setShowAddVocabSheet(show: Boolean) = _uiState.update { it.copy(showAddVocabSheet = show) }

    fun addVocab(
        kanji: String,
        kana: String,
        romaji: String,
        meaning: String,
        level: String,
        category: String,
        exJp: String,
        exId: String
    ) {
        if (kana.isBlank() || romaji.isBlank() || meaning.isBlank()) return
        val newItem = VocabItem(
            id = "custom_${System.currentTimeMillis()}",
            level = level,
            category = category,
            kanji = kanji.ifBlank { kana },
            kana = kana.trim(),
            romaji = romaji.trim(),
            meaning = meaning.trim(),
            exJp = exJp.trim(),
            exId = exId.trim()
        )
        _uiState.update { s ->
            val updated = listOf(newItem) + s.vocabList
            repo.saveVocabChanges(updated)
            s.copy(vocabList = updated, showAddVocabSheet = false)
        }
        showToast("\"${newItem.kanji}\" ditambahkan!", ToastType.SUCCESS)
    }

    // ---- Excel & JSON Import/Export ----
    fun openImportExcelSheet() {
        _uiState.update {
            it.copy(
                showImportExcelSheet = true,
                excelPreview = null,
                excelFilename = "",
                excelSkipDuplicates = true
            )
        }
    }

    fun closeImportExcelSheet() = _uiState.update { it.copy(showImportExcelSheet = false) }
    fun setExcelSkipDuplicates(skip: Boolean) = _uiState.update { it.copy(excelSkipDuplicates = skip) }

    fun parseExcelFile(filename: String, input: InputStream) {
        val result = ExcelHelper.readVocabExcel(input)
        _uiState.update { it.copy(excelFilename = filename, excelPreview = result) }
    }

    fun confirmExcelImport() {
        val preview = _uiState.value.excelPreview ?: return
        if (preview.validRows.isEmpty()) return
        val skipDup = _uiState.value.excelSkipDuplicates

        _uiState.update { s ->
            val existingKeys = s.vocabList.map { "${it.kana}|${it.meaning.lowercase()}" }.toMutableSet()
            val existingIds = s.vocabList.map { it.id }.toMutableSet()
            var dupCount = 0
            var updCount = 0
            val newItems = mutableListOf<VocabItem>()
            val updatesById = mutableMapOf<String, VocabItem>()

            preview.validRows.forEach { item ->
                val key = "${item.kana}|${item.meaning.lowercase()}"
                when {
                    item.id in existingIds -> {
                        updatesById[item.id] = item
                        updCount++
                    }
                    skipDup && key in existingKeys -> dupCount++
                    else -> {
                        existingKeys.add(key)
                        existingIds.add(item.id)
                        newItems.add(item)
                    }
                }
            }

            val merged = newItems + s.vocabList.map { updatesById[it.id] ?: it }
            repo.saveVocabChanges(merged)
            val dupMsg = if (dupCount > 0) " ($dupCount duplikat dilewati)" else ""
            showToast(
                "Import selesai: ${newItems.size} ditambahkan, $updCount diperbarui$dupMsg.",
                ToastType.SUCCESS
            )
            s.copy(
                vocabList = merged,
                showImportExcelSheet = false,
                fcSelectedGroup = null
            )
        }
    }

    fun exportVocabExcel(output: OutputStream) {
        val items = _uiState.value.vocabList
        if (items.isEmpty()) {
            showToast("Belum ada kosakata untuk diekspor.", ToastType.INFO)
            return
        }
        ExcelHelper.writeVocabExcel(items, output)
        showToast("${items.size} kosakata berhasil diekspor ke Excel.", ToastType.SUCCESS)
    }

    fun exportExcelTemplate(output: OutputStream) {
        ExcelHelper.writeTemplateExcel(output)
        showToast("Template Excel berhasil disimpan.", ToastType.SUCCESS)
    }

    fun exportVocabJson(output: OutputStream) {
        val items = _uiState.value.vocabList
        val payload = JSONObject().apply {
            put("app", "NihongoZero")
            put("type", "kotoba")
            put("version", 1)
            put("exportedAt", Instant.now().toString())
            put("data", repo.vocabListToJson(items))
        }
        output.write(payload.toString(2).toByteArray(Charsets.UTF_8))
        showToast("${items.size} kosakata berhasil diekspor ke JSON.", ToastType.SUCCESS)
    }

    fun importVocabJson(rawJson: String) {
        runCatching {
            val trimmed = rawJson.trim()
            val arr = if (trimmed.startsWith("[")) {
                JSONArray(trimmed)
            } else {
                val obj = JSONObject(trimmed)
                if (obj.optString("type") != "kotoba" || !obj.has("data")) {
                    throw IllegalArgumentException("Format JSON bukan file backup Kotoba NihongoZero.")
                }
                obj.getJSONArray("data")
            }

            val valid = mutableListOf<VocabItem>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val kana = o.optString("kana").ifBlank { o.optString("furigana") }.trim()
                val meaning = o.optString("meaning").ifBlank { o.optString("arti") }.trim()
                if (kana.isBlank() || meaning.isBlank()) continue
                valid.add(
                    VocabItem(
                        id = o.optString("id").ifBlank { "json_${System.currentTimeMillis()}_$i" },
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
            if (valid.isEmpty()) throw IllegalArgumentException("Tidak ada data kosakata valid.")

            _uiState.update { s ->
                val existingIds = s.vocabList.map { it.id }.toMutableSet()
                val existingKeys = s.vocabList.map { "${it.kana}|${it.meaning.lowercase()}" }.toMutableSet()
                val updates = mutableMapOf<String, VocabItem>()
                val additions = mutableListOf<VocabItem>()
                var updated = 0

                valid.forEach { item ->
                    val key = "${item.kana}|${item.meaning.lowercase()}"
                    when {
                        item.id in existingIds -> {
                            updates[item.id] = item
                            updated++
                        }
                        key !in existingKeys -> {
                            additions.add(item)
                            existingIds.add(item.id)
                            existingKeys.add(key)
                        }
                    }
                }
                val merged = additions + s.vocabList.map { updates[it.id] ?: it }
                repo.saveVocabChanges(merged)
                showToast("Import JSON selesai: ${additions.size} ditambahkan, $updated diperbarui.", ToastType.SUCCESS)
                s.copy(vocabList = merged, fcSelectedGroup = null)
            }
        }.onFailure { err ->
            showToast(err.message ?: "Gagal membaca file JSON.", ToastType.WARNING)
        }
    }

    // ---- Grammar & Kanji ----
    fun updateGrammarSearch(q: String) = _uiState.update { it.copy(grammarSearch = q) }
    fun setGrammarLevel(level: String) = _uiState.update { it.copy(grammarLevelFilter = level) }
    fun updateKanjiSearch(q: String) = _uiState.update { it.copy(kanjiSearch = q) }
    fun setKanjiLevel(level: String) = _uiState.update { it.copy(kanjiLevelFilter = level) }

    // ---- Flashcard ----
    fun setFlashcardDeckFilter(filter: String) = _uiState.update { it.copy(fcDeckFilter = filter) }
    fun setFlashcardFurigana(show: Boolean) = _uiState.update { it.copy(fcShowFurigana = show) }
    fun setFlashcardRomaji(show: Boolean) = _uiState.update { it.copy(fcShowRomaji = show) }

    fun getFlashcardBasePool(): List<VocabItem> {
        val s = _uiState.value
        return when (s.fcDeckFilter) {
            "N5" -> s.vocabList.filter { it.level == "N5" }
            "N4" -> s.vocabList.filter { it.level == "N4" }
            "UNMASTERED" -> s.vocabList.filter { it.id !in s.masteredIds }
            else -> s.vocabList
        }
    }

    fun selectFlashcardGroup(groupIndex: Int) {
        val pool = getFlashcardBasePool()
        val start = groupIndex * 20
        val end = (start + 20).coerceAtMost(pool.size)
        if (start >= pool.size) return
        val cards = pool.subList(start, end)
        _uiState.update {
            it.copy(
                fcSelectedGroup = groupIndex,
                fcDeck = cards,
                fcIndex = 0,
                fcFlipped = false
            )
        }
    }

    fun backToFlashcardGroups() {
        _uiState.update { it.copy(fcSelectedGroup = null, fcFlipped = false) }
    }

    fun flipFlashcard() = _uiState.update { it.copy(fcFlipped = !it.fcFlipped) }

    fun nextFlashcard() {
        _uiState.update { s ->
            if (s.fcDeck.isEmpty()) s
            else s.copy(fcFlipped = false, fcIndex = (s.fcIndex + 1) % s.fcDeck.size)
        }
    }

    fun prevFlashcard() {
        _uiState.update { s ->
            if (s.fcDeck.isEmpty()) s
            else s.copy(fcFlipped = false, fcIndex = (s.fcIndex - 1 + s.fcDeck.size) % s.fcDeck.size)
        }
    }

    fun shuffleFlashcards() {
        _uiState.update { s ->
            if (s.fcDeck.size <= 1) s
            else s.copy(fcDeck = s.fcDeck.shuffled(), fcIndex = 0, fcFlipped = false)
        }
        showToast("Kartu diacak!", ToastType.INFO)
    }

    fun markFlashcardStatus(mastered: Boolean) {
        val s = _uiState.value
        val card = s.fcDeck.getOrNull(s.fcIndex) ?: return
        val nextMastered = s.masteredIds.toMutableSet()
        if (mastered) {
            nextMastered.add(card.id)
            showToast("\"${card.kanji.ifBlank { card.kana }}\" ditandai hafal!", ToastType.SUCCESS)
        } else {
            nextMastered.remove(card.id)
            showToast("Ditandai untuk diulangi lagi.", ToastType.WARNING)
        }
        repo.saveMasteredIds(nextMastered)

        if (s.fcDeckFilter == "UNMASTERED" && mastered) {
            val remaining = s.fcDeck.toMutableList().apply { removeAt(s.fcIndex) }
            val nextIdx = if (s.fcIndex >= remaining.size) 0 else s.fcIndex
            _uiState.update {
                it.copy(
                    masteredIds = nextMastered,
                    fcDeck = remaining,
                    fcIndex = nextIdx,
                    fcFlipped = false
                )
            }
        } else {
            _uiState.update { it.copy(masteredIds = nextMastered) }
            nextFlashcard()
        }
    }

    // ---- Practice: Kotoba Quiz ----
    fun switchPracticeType(type: PracticeType) {
        _uiState.update {
            it.copy(
                practiceType = type,
                vqScreen = if (type == PracticeType.KOTOBA) "SETUP" else it.vqScreen,
                gqScreen = if (type == PracticeType.BUNPOU) "HOME" else it.gqScreen,
                activeDokkaiStory = if (type == PracticeType.DOKKAI) null else it.activeDokkaiStory
            )
        }
    }

    fun setVqLevel(level: String) = _uiState.update { it.copy(vqLevel = level) }
    fun setVqDirection(dir: VocabQuizDirection) = _uiState.update { it.copy(vqDirection = dir) }
    fun setVqCount(count: Int) = _uiState.update { it.copy(vqCount = count) }
    fun setVqFurigana(show: Boolean) = _uiState.update { it.copy(vqShowFurigana = show) }

    private fun quizAnswerFor(item: VocabItem, dir: VocabQuizDirection): String = when (dir) {
        VocabQuizDirection.JP_ID -> item.meaning
        VocabQuizDirection.JP_KANA -> item.kana
        VocabQuizDirection.ID_JP -> item.kanji
    }

    private fun hasKanjiOrKatakana(text: String): Boolean {
        return text.any { ch ->
            val block = Character.UnicodeBlock.of(ch)
            block == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS ||
                block == Character.UnicodeBlock.KATAKANA
        }
    }

    fun startVocabQuiz() {
        val s = _uiState.value
        var pool = s.vocabList.filter { it.level == s.vqLevel && it.kanji.isNotBlank() && it.kana.isNotBlank() && it.meaning.isNotBlank() }
        if (s.vqDirection == VocabQuizDirection.JP_KANA) {
            pool = pool.filter { hasKanjiOrKatakana(it.kanji) }
        }
        val uniquePool = pool.distinctBy { quizAnswerFor(it, s.vqDirection) }
        if (uniquePool.size < 4) {
            showToast("Kosakata ${s.vqLevel} belum cukup untuk kuis.", ToastType.WARNING)
            return
        }
        val amount = minOf(s.vqCount, uniquePool.size)
        val questions = uniquePool.shuffled().take(amount).map { item ->
            val correct = quizAnswerFor(item, s.vqDirection)
            val distractors = uniquePool.filter { quizAnswerFor(it, s.vqDirection) != correct }
                .shuffled()
                .take(3)
                .map { quizAnswerFor(it, s.vqDirection) }
            VocabQuizQuestion(
                item = item,
                correct = correct,
                options = (listOf(correct) + distractors).shuffled()
            )
        }
        _uiState.update {
            it.copy(
                vqScreen = "PLAY",
                vqQuestions = questions,
                vqIndex = 0,
                vqScore = 0,
                vqAnswers = emptyList(),
                vqShowFurigana = false,
                vqSelectedOption = null
            )
        }
    }

    fun answerVocabQuiz(optionIndex: Int) {
        val s = _uiState.value
        if (s.vqSelectedOption != null) return
        val q = s.vqQuestions.getOrNull(s.vqIndex) ?: return
        val chosen = q.options[optionIndex]
        val isCorrect = chosen == q.correct
        val answer = VocabQuizAnswer(chosen, isCorrect, q.correct, q.item)
        val answeredIdx = s.vqIndex
        val activeSet = s.vqQuestions

        _uiState.update {
            it.copy(
                vqSelectedOption = optionIndex,
                vqScore = if (isCorrect) it.vqScore + 1 else it.vqScore,
                vqAnswers = it.vqAnswers + answer
            )
        }

        viewModelScope.launch {
            delay(550)
            val curr = _uiState.value
            if (curr.vqQuestions === activeSet && curr.vqIndex == answeredIdx) {
                val nextIdx = answeredIdx + 1
                if (nextIdx >= curr.vqQuestions.size) {
                    _uiState.update { it.copy(vqScreen = "RESULT", vqSelectedOption = null) }
                } else {
                    _uiState.update { it.copy(vqIndex = nextIdx, vqSelectedOption = null) }
                }
            }
        }
    }

    fun resetVocabQuiz() {
        _uiState.update { it.copy(vqScreen = "SETUP", vqQuestions = emptyList(), vqSelectedOption = null) }
    }

    // ---- Practice: Bunpou Quiz ----
    fun setGqMode(mode: String) = _uiState.update { it.copy(gqMode = mode) }
    fun setGqLevel(level: String) = _uiState.update { it.copy(gqLevel = level) }
    fun setGqCount(count: Int) = _uiState.update { it.copy(gqCount = count) }

    fun startGrammarQuiz() {
        val s = _uiState.value
        val questions = GrammarQuizGenerator.generateSession(
            level = s.gqLevel,
            mode = s.gqMode,
            count = s.gqCount,
            grammarBank = allGrammar,
            customQuestions = s.studioQuestions,
            vocabList = s.vocabList
        )
        if (questions.isEmpty()) {
            showToast("Belum cukup soal untuk mode ini.", ToastType.WARNING)
            return
        }
        _uiState.update {
            it.copy(
                gqScreen = "PLAY",
                gqQuestions = questions,
                gqIndex = 0,
                gqScore = 0,
                gqAnswers = emptyList(),
                gqSelectedChunks = emptyList(),
                gqChosenValue = null,
                gqFeedback = if (questions.first().type == "combine") {
                    "Pilih potongan sesuai urutan kalimat."
                } else {
                    "Pilih satu jawaban. Soal berikutnya muncul otomatis."
                }
            )
        }
    }

    fun toggleGrammarChunk(chunkIndex: Int) {
        _uiState.update { s ->
            if (s.gqChosenValue != null) return@update s
            val list = s.gqSelectedChunks.toMutableList()
            if (chunkIndex in list) list.remove(chunkIndex) else list.add(chunkIndex)
            s.copy(gqSelectedChunks = list)
        }
    }

    fun submitGrammarOrder() {
        val s = _uiState.value
        val q = s.gqQuestions.getOrNull(s.gqIndex) ?: return
        if (s.gqSelectedChunks.size != q.chunks.size) {
            showToast("Pilih semua potongan kalimat dulu ya.", ToastType.WARNING)
            return
        }
        val chosen = s.gqSelectedChunks.joinToString("") { q.chunks[it] }
        submitGrammarAnswer(chosen, q.correct)
    }

    fun answerGrammarOption(optionIndex: Int) {
        val s = _uiState.value
        val q = s.gqQuestions.getOrNull(s.gqIndex) ?: return
        submitGrammarAnswer(q.options[optionIndex], q.correct)
    }

    private fun submitGrammarAnswer(chosen: String, correct: String) {
        val s = _uiState.value
        if (s.gqChosenValue != null) return
        val q = s.gqQuestions.getOrNull(s.gqIndex) ?: return
        val ok = chosen == correct
        val answer = GrammarQuizAnswer(chosen, correct, ok, q.pattern, q.title, q.explanation)
        val idx = s.gqIndex
        val qs = s.gqQuestions

        _uiState.update {
            it.copy(
                gqChosenValue = chosen,
                gqScore = if (ok) it.gqScore + 1 else it.gqScore,
                gqAnswers = it.gqAnswers + answer,
                gqFeedback = if (ok) "✓ Benar!" else "Belum tepat. $correct"
            )
        }

        viewModelScope.launch {
            delay(750)
            val curr = _uiState.value
            if (curr.gqQuestions === qs && curr.gqIndex == idx) {
                val nextIdx = idx + 1
                if (nextIdx >= curr.gqQuestions.size) {
                    _uiState.update { it.copy(gqScreen = "RESULT", gqChosenValue = null) }
                } else {
                    val nextQ = curr.gqQuestions[nextIdx]
                    _uiState.update {
                        it.copy(
                            gqIndex = nextIdx,
                            gqSelectedChunks = emptyList(),
                            gqChosenValue = null,
                            gqFeedback = if (nextQ.type == "combine") {
                                "Pilih potongan sesuai urutan kalimat."
                            } else {
                                "Pilih satu jawaban. Soal berikutnya muncul otomatis."
                            }
                        )
                    }
                }
            }
        }
    }

    fun resetGrammarQuiz() {
        _uiState.update { it.copy(gqScreen = "HOME", gqQuestions = emptyList(), gqChosenValue = null) }
    }

    // ---- Dokkai ----
    fun openDokkaiStory(story: DokkaiStory) {
        _uiState.update {
            it.copy(
                activeDokkaiStory = story,
                dokkaiShowFurigana = true,
                dokkaiShowTranslation = false
            )
        }
    }

    fun closeDokkaiReader() = _uiState.update { it.copy(activeDokkaiStory = null) }
    fun setDokkaiFurigana(show: Boolean) = _uiState.update { it.copy(dokkaiShowFurigana = show) }
    fun setDokkaiTranslation(show: Boolean) = _uiState.update { it.copy(dokkaiShowTranslation = show) }

    fun saveDokkaiStory(
        editingId: String?,
        title: String,
        level: String,
        genre: String,
        description: String,
        jpText: String,
        translationText: String
    ): Boolean {
        val jpLines = jpText.split(Regex("\\r?\\n")).map { it.trim() }.filter { it.isNotEmpty() }
        if (title.isBlank() || jpLines.isEmpty()) {
            showToast("Judul dan teks Jepang wajib diisi.", ToastType.WARNING)
            return false
        }
        val idLines = translationText.split(Regex("\\r?\\n")).map { it.trim() }
        val paragraphs = jpLines.mapIndexed { i, t -> DokkaiParagraph(t, idLines.getOrElse(i) { "" }) }
        val id = editingId ?: ("DK-" + System.currentTimeMillis().toString(36).uppercase())
        val story = DokkaiStory(
            id = id,
            title = title.trim(),
            level = level,
            genre = genre.trim(),
            description = description.trim(),
            paragraphs = paragraphs,
            updatedAt = Instant.now().toString()
        )
        _uiState.update { s ->
            val list = s.dokkaiStories.toMutableList()
            val idx = list.indexOfFirst { it.id == id }
            if (idx >= 0) list[idx] = story else list.add(story)
            repo.saveDokkaiStories(list)
            s.copy(dokkaiStories = list)
        }
        showToast("Cerita Dokkai disimpan.", ToastType.SUCCESS)
        return true
    }

    fun deleteDokkaiStory(id: String) {
        _uiState.update { s ->
            val list = s.dokkaiStories.filterNot { it.id == id }
            repo.saveDokkaiStories(list)
            s.copy(dokkaiStories = list)
        }
        showToast("Cerita Dokkai dihapus.", ToastType.INFO)
    }

    fun exportDokkaiJson(output: OutputStream) {
        val stories = _uiState.value.dokkaiStories
        val arr = JSONArray().apply {
            stories.forEach { s ->
                val pArr = JSONArray().apply {
                    s.paragraphs.forEach { p ->
                        put(JSONObject().apply {
                            put("text", p.text)
                            put("translation", p.translation)
                        })
                    }
                }
                put(JSONObject().apply {
                    put("id", s.id)
                    put("title", s.title)
                    put("level", s.level)
                    put("genre", s.genre)
                    put("description", s.description)
                    put("paragraphs", pArr)
                })
            }
        }
        val payload = JSONObject().apply {
            put("format", "NihongoZero Dokkai Library")
            put("version", 1)
            put("stories", arr)
        }
        output.write(payload.toString(2).toByteArray(Charsets.UTF_8))
        showToast("Library Dokkai berhasil diekspor.", ToastType.SUCCESS)
    }

    fun importDokkaiJson(rawJson: String) {
        runCatching {
            val trimmed = rawJson.trim()
            val arr = if (trimmed.startsWith("[")) JSONArray(trimmed)
            else JSONObject(trimmed).getJSONArray("stories")

            _uiState.update { s ->
                val map = s.dokkaiStories.associateBy { it.id }.toMutableMap()
                var added = 0
                var updated = 0
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val title = o.optString("title").trim()
                    val pArr = o.optJSONArray("paragraphs") ?: continue
                    val paragraphs = buildList {
                        for (j in 0 until pArr.length()) {
                            val po = pArr.optJSONObject(j) ?: continue
                            val text = po.optString("text")
                            if (text.isNotBlank()) add(DokkaiParagraph(text, po.optString("translation")))
                        }
                    }
                    if (title.isBlank() || paragraphs.isEmpty()) continue
                    val id = o.optString("id").ifBlank { "DK-IMP-${System.currentTimeMillis().toString(36)}-$i" }
                    if (id in map) updated++ else added++
                    map[id] = DokkaiStory(
                        id = id,
                        title = title,
                        level = o.optString("level", "Umum"),
                        genre = o.optString("genre"),
                        description = o.optString("description"),
                        paragraphs = paragraphs
                    )
                }
                val list = map.values.toList()
                repo.saveDokkaiStories(list)
                showToast("Import Dokkai selesai: $added ditambahkan, $updated diperbarui.", ToastType.SUCCESS)
                s.copy(dokkaiStories = list)
            }
        }.onFailure { err ->
            showToast("Gagal import Dokkai: ${err.message}", ToastType.WARNING)
        }
    }

    // ---- Question Studio ----
    fun setStudioFilterLevel(level: String) = _uiState.update { it.copy(studioFilterLevel = level) }

    fun saveStudioQuestion(
        editingId: String?,
        level: String,
        mode: String,
        question: String,
        choiceA: String,
        choiceB: String,
        choiceC: String,
        choiceD: String,
        answer: String,
        pattern: String,
        explanation: String
    ): Boolean {
        val choices = mapOf("A" to choiceA.trim(), "B" to choiceB.trim(), "C" to choiceC.trim(), "D" to choiceD.trim())
        if (question.isBlank() || choices.values.any { it.isBlank() }) {
            showToast("Pertanyaan dan keempat pilihan wajib diisi.", ToastType.WARNING)
            return false
        }
        val id = editingId ?: ("Q-" + System.currentTimeMillis().toString(36).uppercase())
        val item = StudioQuestion(
            id = id,
            level = level,
            mode = mode,
            question = question.trim(),
            choices = choices,
            answer = answer,
            pattern = pattern.trim(),
            explanation = explanation.trim(),
            updatedAt = Instant.now().toString()
        )
        _uiState.update { s ->
            val list = s.studioQuestions.toMutableList()
            val idx = list.indexOfFirst { it.id == id }
            if (idx >= 0) list[idx] = item else list.add(item)
            repo.saveStudioQuestions(list)
            s.copy(studioQuestions = list)
        }
        showToast("Soal berhasil disimpan.", ToastType.SUCCESS)
        return true
    }

    fun deleteStudioQuestion(id: String) {
        _uiState.update { s ->
            val list = s.studioQuestions.filterNot { it.id == id }
            repo.saveStudioQuestions(list)
            s.copy(studioQuestions = list)
        }
        showToast("Soal $id dihapus.", ToastType.INFO)
    }

    fun exportStudioQuestionsJson(output: OutputStream) {
        val items = _uiState.value.studioQuestions
        val arr = JSONArray().apply {
            items.forEach { q ->
                put(JSONObject().apply {
                    put("id", q.id)
                    put("level", q.level)
                    put("mode", q.mode)
                    put("question", q.question)
                    put("choices", JSONObject(q.choices))
                    put("answer", q.answer)
                    put("pattern", q.pattern)
                    put("explanation", q.explanation)
                    put("updatedAt", q.updatedAt)
                })
            }
        }
        val payload = JSONObject().apply {
            put("format", "NihongoZero Question Bank")
            put("version", 1)
            put("questions", arr)
        }
        output.write(payload.toString(2).toByteArray(Charsets.UTF_8))
        showToast("Bank soal berhasil diekspor.", ToastType.SUCCESS)
    }

    fun importStudioQuestionsJson(rawJson: String) {
        runCatching {
            val trimmed = rawJson.trim()
            val arr = if (trimmed.startsWith("[")) JSONArray(trimmed)
            else JSONObject(trimmed).getJSONArray("questions")
            _uiState.update { s ->
                val map = s.studioQuestions.associateBy { it.id }.toMutableMap()
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val question = o.optString("question").trim()
                    val cObj = o.optJSONObject("choices") ?: continue
                    val choices = mapOf(
                        "A" to cObj.optString("A").trim(),
                        "B" to cObj.optString("B").trim(),
                        "C" to cObj.optString("C").trim(),
                        "D" to cObj.optString("D").trim()
                    )
                    val answer = o.optString("answer")
                    if (question.isBlank() || choices.values.any { it.isBlank() } || answer !in listOf("A", "B", "C", "D")) continue
                    val id = o.optString("id").ifBlank { "Q-IMP-${System.currentTimeMillis().toString(36)}-$i" }
                    map[id] = StudioQuestion(
                        id = id,
                        level = if (o.optString("level") == "N4") "N4" else "N5",
                        mode = o.optString("mode").let { if (it in listOf("particle", "correct", "combine")) it else "particle" },
                        question = question,
                        choices = choices,
                        answer = answer,
                        pattern = o.optString("pattern"),
                        explanation = o.optString("explanation")
                    )
                }
                val list = map.values.toList()
                repo.saveStudioQuestions(list)
                showToast("Import bank soal selesai.", ToastType.SUCCESS)
                s.copy(studioQuestions = list)
            }
        }.onFailure { err ->
            showToast("Gagal import: ${err.message}", ToastType.WARNING)
        }
    }
}
