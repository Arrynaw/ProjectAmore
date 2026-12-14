package com.amoreproject.nihongozero.data

import com.amoreproject.nihongozero.model.GrammarItem
import com.amoreproject.nihongozero.model.GrammarQuizQuestion
import com.amoreproject.nihongozero.model.StudioQuestion
import com.amoreproject.nihongozero.model.VocabItem

object GrammarQuizGenerator {

    private data class VerbForms(
        val stem: String,
        val te: String,
        val ta: String,
        val nai: String,
        val dict: String
    )

    private data class ParticleTemplate(
        val jp: String,
        val answer: String,
        val choices: List<String>,
        val id: String
    )

    private val safeGeneratedIds = setOf(
        "g2", "g3", "g4", "g5", "g6", "g7", "g12",
        "gx063", "gx064", "gx065", "gx068", "gx069", "gx070", "gx071", "gx072", "gx074", "gx075", "gx076",
        "gx077", "gx078", "gx079", "gx080", "gx081", "gx082", "gx083", "gx084", "gx085", "gx100", "gx107",
        "gx117", "gx118", "gx119", "gx124", "gx125", "gx126", "gx142", "gx143", "gx144", "gx145", "gx146",
        "gx147", "gx148", "gx152", "gx153", "gx154", "gx155", "gx156"
    )

    private val bankTemplates = listOf(
        ParticleTemplate("私は毎日学校___行きます。", "へ", listOf("へ", "を", "が", "で"), "Saya pergi ke sekolah setiap hari."),
        ParticleTemplate("図書館___本を読みます。", "で", listOf("で", "に", "を", "は"), "Saya membaca buku di perpustakaan."),
        ParticleTemplate("これは友達___プレゼントです。", "の", listOf("の", "を", "が", "へ"), "Ini hadiah dari/untuk teman."),
        ParticleTemplate("毎朝七時___起きます。", "に", listOf("に", "で", "を", "が"), "Saya bangun pukul tujuh setiap pagi."),
        ParticleTemplate("水___飲みます。", "を", listOf("を", "に", "へ", "で"), "Saya minum air."),
        ParticleTemplate("教室___先生がいます。", "に", listOf("に", "を", "へ", "と"), "Ada guru di ruang kelas."),
        ParticleTemplate("友達___映画を見ました。", "と", listOf("と", "を", "が", "で"), "Saya menonton film bersama teman."),
        ParticleTemplate("日曜日___勉強しません。", "は", listOf("は", "を", "に", "へ"), "Hari Minggu saya tidak belajar.")
    )

    private val generatedTemplates = listOf(
        ParticleTemplate("母___手紙を書きます。", "に", listOf("に", "を", "で", "へ"), "Saya menulis surat kepada ibu."),
        ParticleTemplate("駅___友達を待ちます。", "で", listOf("で", "に", "を", "が"), "Saya menunggu teman di stasiun."),
        ParticleTemplate("りんご___二つ買いました。", "を", listOf("を", "が", "に", "と"), "Saya membeli dua buah apel."),
        ParticleTemplate("妹___一緒に買い物します。", "と", listOf("と", "の", "へ", "を"), "Saya berbelanja bersama adik perempuan."),
        ParticleTemplate("机の上___本があります。", "に", listOf("に", "で", "を", "へ"), "Ada buku di atas meja."),
        ParticleTemplate("バス___学校へ行きます。", "で", listOf("で", "に", "を", "が"), "Saya pergi ke sekolah dengan bus."),
        ParticleTemplate("先生___日本語を習います。", "に", listOf("に", "を", "で", "の"), "Saya belajar bahasa Jepang dari guru."),
        ParticleTemplate("公園___犬がいます。", "に", listOf("に", "で", "を", "と"), "Ada anjing di taman.")
    )

    private val n4BankTemplates = listOf(
        ParticleTemplate("財布に千円___ありません。", "しか", listOf("しか", "だけ", "まで", "ほど"), "Di dompet hanya ada seribu yen."),
        ParticleTemplate("日本の文化___勉強しています。", "について", listOf("について", "によって", "として", "までに"), "Saya sedang belajar tentang budaya Jepang."),
        ParticleTemplate("この病院で医者___働いています。", "として", listOf("として", "について", "しか", "ほど"), "Saya bekerja sebagai dokter di rumah sakit ini."),
        ParticleTemplate("会議は三時___終わります。", "までに", listOf("までに", "しか", "について", "として"), "Rapat akan selesai paling lambat pukul tiga."),
        ParticleTemplate("授業の___、携帯電話を使わないでください。", "間", listOf("間", "だけ", "ほど", "しか"), "Jangan gunakan ponsel selama pelajaran."),
        ParticleTemplate("日曜日___家で休みます。", "だけ", listOf("だけ", "しか", "によって", "として"), "Saya beristirahat di rumah hanya pada hari Minggu."),
        ParticleTemplate("この建物は有名な建築家___設計されました。", "によって", listOf("によって", "について", "として", "までに"), "Gedung ini dirancang oleh arsitek terkenal."),
        ParticleTemplate("りんごやバナナ___買いました。", "など", listOf("など", "しか", "ほど", "までに"), "Saya membeli apel, pisang, dan sebagainya."),
        ParticleTemplate("駅___学校まで歩きます。", "から", listOf("から", "しか", "として", "ほど"), "Saya berjalan kaki dari stasiun sampai sekolah."),
        ParticleTemplate("この薬は一日に三回___飲んでください。", "ずつ", listOf("ずつ", "しか", "など", "として"), "Minumlah obat ini tiga kali sehari."),
        ParticleTemplate("兄は私___背が高いです。", "より", listOf("より", "しか", "について", "までに"), "Kakak lebih tinggi daripada saya."),
        ParticleTemplate("駅に着く___電話してください。", "前に", listOf("前に", "しか", "として", "など"), "Teleponlah sebelum tiba di stasiun."),
        ParticleTemplate("日本へ行った___、京都にも行きました。", "とき", listOf("とき", "しか", "ほど", "について"), "Saat pergi ke Jepang, saya juga pergi ke Kyoto."),
        ParticleTemplate("雨が降っている___、出かけません。", "ので", listOf("ので", "しか", "として", "までに"), "Karena sedang hujan, saya tidak pergi keluar."),
        ParticleTemplate("この仕事は田中さん___頼みました。", "に", listOf("に", "しか", "ほど", "など"), "Pekerjaan ini saya minta kepada Tanaka."),
        ParticleTemplate("毎日一時間___日本語を勉強します。", "ぐらい", listOf("ぐらい", "しか", "として", "について"), "Saya belajar bahasa Jepang sekitar satu jam setiap hari.")
    )

    private val n4GeneratedTemplates = listOf(
        ParticleTemplate("この店では現金___使えません。", "しか", listOf("しか", "だけ", "ほど", "など"), "Di toko ini hanya uang tunai yang bisa digunakan."),
        ParticleTemplate("日本の歴史___レポートを書きました。", "について", listOf("について", "として", "によって", "までに"), "Saya menulis laporan tentang sejarah Jepang."),
        ParticleTemplate("彼は通訳___働いています。", "として", listOf("として", "しか", "ほど", "間"), "Dia bekerja sebagai penerjemah."),
        ParticleTemplate("明日の朝九時___宿題を出してください。", "までに", listOf("までに", "について", "しか", "など"), "Kumpulkan PR paling lambat besok pukul sembilan pagi."),
        ParticleTemplate("夏休みの___、国へ帰るつもりです。", "間に", listOf("間に", "だけ", "しか", "として"), "Selama liburan musim panas, saya berniat pulang ke negara asal."),
        ParticleTemplate("この機械は子供___使えます。", "でも", listOf("でも", "しか", "ほど", "によって"), "Mesin ini bahkan bisa digunakan oleh anak-anak."),
        ParticleTemplate("この町は昔___ずっと便利になりました。", "より", listOf("より", "しか", "など", "として"), "Kota ini jauh lebih nyaman daripada dahulu."),
        ParticleTemplate("一週間___三回プールへ行きます。", "に", listOf("に", "しか", "について", "ほど"), "Saya pergi ke kolam renang tiga kali dalam seminggu."),
        ParticleTemplate("駅の近く___新しい店ができました。", "に", listOf("に", "しか", "として", "までに"), "Sebuah toko baru telah dibuka di dekat stasiun."),
        ParticleTemplate("先生___質問してもいいですか。", "に", listOf("に", "しか", "ほど", "など"), "Bolehkah saya bertanya kepada guru?"),
        ParticleTemplate("この説明は子供___分かります。", "にも", listOf("にも", "しか", "として", "までに"), "Penjelasan ini bahkan bisa dipahami anak-anak."),
        ParticleTemplate("仕事が終わった___、買い物に行きます。", "あとで", listOf("あとで", "しか", "ほど", "について"), "Setelah pekerjaan selesai, saya pergi berbelanja."),
        ParticleTemplate("風邪をひいた___、学校を休みました。", "ので", listOf("ので", "しか", "として", "など"), "Karena masuk angin, saya tidak masuk sekolah."),
        ParticleTemplate("この写真は友達___撮ってもらいました。", "に", listOf("に", "しか", "ほど", "までに"), "Foto ini saya minta diambil oleh teman."),
        ParticleTemplate("毎日少し___漢字を覚えています。", "ずつ", listOf("ずつ", "しか", "として", "など"), "Saya menghafal kanji sedikit demi sedikit setiap hari."),
        ParticleTemplate("日本語は勉強すればする___面白くなります。", "ほど", listOf("ほど", "しか", "として", "までに"), "Semakin dipelajari, bahasa Jepang semakin menarik.")
    )

    private fun firstWord(value: String): String = value.split("/").firstOrNull()?.trim().orEmpty()

    private fun verbForms(v: VocabItem): VerbForms? {
        val kana = firstWord(v.kana).replace("\\s".toRegex(), "")
        val kanji = firstWord(v.kanji.ifBlank { kana })
        if (kana.isBlank()) return null
        val irregular = mapOf(
            "する" to VerbForms("し", "して", "した", "しない", kanji),
            "くる" to VerbForms("き", "きて", "きた", "こない", kanji),
            "来る" to VerbForms("き", "きて", "きた", "こない", kanji),
            "行く" to VerbForms("いき", "いって", "いった", "いかない", kanji),
            "いく" to VerbForms("いき", "いって", "いった", "いかない", kanji)
        )
        irregular[kana]?.let { return it }
        irregular[kanji]?.let { return it }

        if (kana.endsWith("する") || kanji.endsWith("する")) {
            val base = if (kanji.endsWith("する")) kanji.dropLast(2) else kana.dropLast(2)
            return VerbForms("${base}し", "${base}して", "${base}した", "${base}しない", kanji)
        }

        val ichidan = setOf("食べる", "飲む")
        val godanExceptions = setOf("帰る", "入る", "走る", "知る", "切る", "要る", "減る", "滑る", "焦る", "しゃべる")
        val prevChar = if (kana.length >= 2) kana[kana.length - 2].toString() else ""
        val isIchidan = kana.endsWith("る") &&
            kanji !in godanExceptions &&
            kana !in godanExceptions &&
            (Regex("[えけせてねべめれげでぜぺ]").matches(prevChar) || kanji in ichidan)

        val last = kana.last().toString()
        val kbase = if (kanji.endsWith("る")) kanji.dropLast(1) else kanji
        if (isIchidan) {
            return VerbForms(kbase, "${kbase}て", "${kbase}た", "${kbase}ない", kanji)
        }

        val row = mapOf(
            "う" to listOf("って", "った", "わない"),
            "つ" to listOf("って", "った", "たない"),
            "る" to listOf("って", "った", "らない"),
            "む" to listOf("んで", "んだ", "まない"),
            "ぶ" to listOf("んで", "んだ", "ばない"),
            "ぬ" to listOf("んで", "んだ", "なない"),
            "く" to listOf("いて", "いた", "かない"),
            "ぐ" to listOf("いで", "いだ", "がない"),
            "す" to listOf("して", "した", "さない")
        )[last] ?: return null

        val stemMap = mapOf(
            "う" to "い", "つ" to "ち", "る" to "り",
            "む" to "み", "ぶ" to "び", "ぬ" to "に",
            "く" to "き", "ぐ" to "ぎ", "す" to "し"
        )
        val kanjiBase = kanji.dropLast(1)
        return VerbForms(
            kanjiBase + (stemMap[last] ?: ""),
            kanjiBase + row[0],
            kanjiBase + row[1],
            kanjiBase + row[2],
            kanji
        )
    }

    private fun generateSentence(
        g: GrammarItem,
        level: String,
        vocabList: List<VocabItem>
    ): Pair<String, String>? {
        val vocab = vocabList.filter { it.level == level && it.kanji.isNotBlank() && it.kana.isNotBlank() }
        val verbs = vocab.filter { it.category == "Kata Kerja" }
            .mapNotNull { v -> verbForms(v)?.let { v to it } }
        val nouns = vocab.filter { it.category == "Kata Benda" && it.kanji.isNotBlank() && it.meaning.isNotBlank() }
        if (verbs.isEmpty()) return null

        val n4Safe = verbs.filter { (v, _) ->
            Regex("読む|書く|話す|泳ぐ|使う|作る|料理する|運転する|勉強する|練習する|教える|習う|買う|食べる|飲む|見る|聞く|歩く|歌う|弾く")
                .containsMatchIn("${v.kanji} ${v.kana}")
        }
        val usable = if (level == "N4" && n4Safe.isNotEmpty()) n4Safe else verbs
        val (v, f) = usable.random()
        val (_, bf) = usable.random()
        val b = usable.firstOrNull { it.second == bf }?.first ?: v

        val objectRules = listOf(
            Regex("食べる|たべる") to Regex("nasi|roti|buah|apel|ikan|daging|telur|sayur|makanan", RegexOption.IGNORE_CASE),
            Regex("飲む|のむ") to Regex("air|minum|teh|kopi|susu|jus", RegexOption.IGNORE_CASE),
            Regex("見る|みる") to Regex("film|video|televisi|tv|foto|gambar|pemandangan", RegexOption.IGNORE_CASE),
            Regex("読む|よむ") to Regex("buku|koran|surat|majalah|novel", RegexOption.IGNORE_CASE),
            Regex("書く|かく") to Regex("surat|nama|kanji|catatan|memo", RegexOption.IGNORE_CASE),
            Regex("聞く|きく") to Regex("musik|lagu|cerita|penjelasan", RegexOption.IGNORE_CASE),
            Regex("買う|かう") to Regex("buku|baju|pakaian|roti|makanan|sepatu", RegexOption.IGNORE_CASE)
        )
        val rule = objectRules.firstOrNull { (vr, _) -> vr.containsMatchIn("${v.kanji} ${v.kana}") }
        val matchingNouns = if (rule != null) nouns.filter { rule.second.containsMatchIn(it.meaning) } else emptyList()
        val obj = matchingNouns.randomOrNull()
        val subject = listOf("私は", "兄は", "妹は", "友達は").random()
        val time = listOf("毎日", "今", "週末に", "昨日").random()

        return when (g.id) {
            "g1" -> nouns.randomOrNull()?.let { "これは${firstWord(it.kanji)}です。" to "Ini adalah ${it.meaning.lowercase()}." }
            "g2" -> "${subject}${time}${obj?.let { firstWord(it.kanji) + "を" } ?: ""}${f.stem}たいです。" to
                "Saya ingin ${firstWord(v.meaning).lowercase()}${obj?.let { " " + it.meaning.lowercase() } ?: ""}${when (time) { "昨日" -> " kemarin"; "週末に" -> " akhir pekan"; else -> " $time" }}."
            "g3" -> "${subject}今${f.te}います。" to "Saya sedang ${v.meaning.lowercase()}."
            "g4" -> "ここで${f.te}もいいですか。" to "Bolehkah ${v.meaning.lowercase()} di sini?"
            "g5" -> "ここで${f.te}はいけません。" to "Tidak boleh ${v.meaning.lowercase()} di sini."
            "g6" -> "ここで${f.nai}でください。" to "Tolong jangan ${v.meaning.lowercase()} di sini."
            "g7" -> "私は一度${f.ta}ことがあります。" to "Saya pernah ${v.meaning.lowercase()} sebelumnya."
            "g8" -> "週末は${f.ta}り、${bf.ta}りします。" to "Akhir pekan saya melakukan kegiatan seperti ${v.meaning.lowercase()} dan ${b.meaning.lowercase()}."
            "g10" -> "毎日${f.nai.replace(Regex("ない$"), "なければなりません")}。" to "Saya harus ${v.meaning.lowercase()} setiap hari."
            "g12" -> "私は${f.dict}ことができます。" to "Saya bisa ${v.meaning.lowercase()}."
            "g13" -> "私は今${f.ta}ばかりです。" to "Saya baru saja ${v.meaning.lowercase()}."
            "g16" -> "${subject}${f.te}しまいました。" to "Saya terlanjur/selesai ${v.meaning.lowercase()}."
            "g17" -> "${subject}明日のために${f.te}おきます。" to "Saya akan ${v.meaning.lowercase()} sebagai persiapan untuk besok."
            "g21" -> "音楽を聞きながら${f.dict}ます。" to "Saya ${v.meaning.lowercase()} sambil mendengarkan musik."
            "g22" -> "一度${f.te}みます。" to "Saya akan mencoba ${v.meaning.lowercase()}."
            "gx063" -> "私は先生に日本語を教えてもらいました。" to "Saya mendapat bantuan guru untuk belajar bahasa Jepang."
            "gx064" -> "友達が駅まで案内してくれました。" to "Teman mengantarkan saya sampai stasiun."
            "gx065" -> "私は弟に日本語を教えてあげました。" to "Saya mengajari adik bahasa Jepang."
            "gx068" -> "母にもっと休んでほしいです。" to "Saya berharap ibu lebih banyak beristirahat."
            "gx069" -> "今日は無理をしないほうがいいです。" to "Sebaiknya hari ini jangan memaksakan diri."
            "gx070" -> "疲れたときは早く寝たほうがいいです。" to "Saat lelah, sebaiknya tidur lebih awal."
            "gx071" -> "毎日日本語を勉強することにしました。" to "Saya memutuskan untuk belajar bahasa Jepang setiap hari."
            "gx072" -> "来月から大阪で働くことになりました。" to "Sudah diputuskan bahwa mulai bulan depan saya bekerja di Osaka."
            "gx074" -> "忘れないようにメモしておきます。" to "Saya mencatat agar tidak lupa."
            "gx075" -> "日本語を勉強するために毎日練習します。" to "Saya berlatih setiap hari demi belajar bahasa Jepang."
            "gx076" -> "来年日本へ行こうと思っています。" to "Saya berniat pergi ke Jepang tahun depan."
            "gx077" -> "これからも日本語を勉強していきます。" to "Mulai sekarang saya akan terus belajar bahasa Jepang."
            "gx078" -> "最近、日本語が少し分かってきました。" to "Akhir-akhir ini saya mulai sedikit memahami bahasa Jepang."
            "gx079" -> "毎朝三十分走り続けています。" to "Saya terus berlari selama tiga puluh menit setiap pagi."
            "gx080" -> "雨が降り始めました。" to "Hujan mulai turun."
            "gx081" -> "宿題をやり終わりました。" to "Saya selesai mengerjakan PR."
            "gx082" -> "赤ちゃんが急に泣き出しました。" to "Bayi tiba-tiba mulai menangis."
            "gx083" -> "この本は読みやすいです。" to "Buku ini mudah dibaca."
            "gx084" -> "この漢字は覚えにくいです。" to "Kanji ini sulit diingat."
            "gx085" -> "昨日、食べすぎました。" to "Kemarin saya makan terlalu banyak."
            "gx100" -> "財布に千円しかありません。" to "Di dompet hanya ada seribu yen."
            "gx107" -> "日本の文化について勉強しています。" to "Saya sedang belajar tentang budaya Jepang."
            "gx117" -> "友達のおかげで、問題が解決しました。" to "Berkat teman, masalahnya terselesaikan."
            "gx118" -> "雨のせいで、試合が中止になりました。" to "Gara-gara hujan, pertandingan dibatalkan."
            "gx119" -> "毎日漢字を読むようにしています。" to "Saya membiasakan diri membaca kanji setiap hari."
            "gx124" -> "健康のために、毎日歩かなくてはいけません。" to "Demi kesehatan, saya harus berjalan kaki setiap hari."
            "gx125" -> "もう帰らないといけません。" to "Saya harus pulang sekarang."
            "gx126" -> "私は日本語で簡単な手紙を書くことができます。" to "Saya bisa menulis surat sederhana dalam bahasa Jepang."
            "gx142" -> "階段に気をつけてください。" to "Tolong berhati-hati terhadap tangga."
            "gx143" -> "私は日本の音楽に興味があります。" to "Saya tertarik pada musik Jepang."
            "gx144" -> "この町は私の故郷に似ています。" to "Kota ini mirip dengan kampung halaman saya."
            "gx145" -> "新しい生活にだんだん慣れてきました。" to "Saya perlahan-lahan mulai terbiasa dengan kehidupan baru."
            "gx146" -> "隣の部屋から大きな音がします。" to "Terdengar suara keras dari kamar sebelah."
            "gx147" -> "机の上に資料が置いてあります。" to "Dokumen sudah diletakkan di atas meja."
            "gx148" -> "窓が開いています。" to "Jendelanya sedang terbuka."
            "gx152" -> "ちょっと飲み物を買ってきます。" to "Saya pergi membeli minuman sebentar lalu kembali."
            "gx153" -> "寒いので、上着を持っていきます。" to "Karena dingin, saya akan membawa jaket."
            "gx154" -> "ここに座ってもいいです。" to "Boleh duduk di sini."
            "gx155" -> "私の趣味は本を読むことです。" to "Hobi saya adalah membaca buku."
            "gx156" -> "このはさみは紙を切るのに使います。" to "Gunting ini digunakan untuk memotong kertas."
            else -> null
        }
    }

    private fun explanationOf(g: GrammarItem): String {
        val ex = g.examples.firstOrNull()
        val tail = if (ex != null) " Contoh: ${ex.jp} (${ex.id})" else ""
        return "${g.pattern} · ${g.title}. ${g.meaning} Rumus: ${g.formula}$tail"
    }

    private fun buildQuestion(
        g: GrammarItem,
        mode: String,
        level: String,
        bank: List<GrammarItem>,
        vocabList: List<VocabItem>,
        source: String
    ): GrammarQuizQuestion? {
        val examples = g.examples.filter { it.jp.isNotBlank() && it.id.isNotBlank() }
        if (examples.isEmpty()) return null
        val generated = if (source == "generator" && g.id in safeGeneratedIds) {
            generateSentence(g, level, vocabList)
        } else null
        val actualMode = if (mode == "mixed") listOf("particle", "correct", "combine").random() else mode
        if (source == "generator" && actualMode != "particle" && generated == null) return null

        val exJp = generated?.first ?: examples.random().jp
        val explanation = explanationOf(g)

        return when (actualMode) {
            "particle" -> {
                val templates = if (level == "N4") {
                    if (source == "generator") n4GeneratedTemplates else n4BankTemplates
                } else {
                    if (source == "generator") generatedTemplates else bankTemplates
                }
                val t = templates.random()
                GrammarQuizQuestion(
                    prompt = "Lengkapi kalimat berikut dengan partikel yang tepat.\n${t.id}",
                    extra = t.jp,
                    options = t.choices.shuffled(),
                    correct = t.answer,
                    pattern = g.pattern,
                    title = g.title,
                    explanation = explanation,
                    type = "particle"
                )
            }
            "correct" -> {
                val distractors = bank.filter { it.id != g.id && it.examples.any { e -> e.jp.isNotBlank() } }
                    .shuffled()
                    .take(3)
                    .map { it.examples.first { e -> e.jp.isNotBlank() }.jp }
                GrammarQuizQuestion(
                    prompt = "Pilih kalimat yang menggunakan pola ${g.pattern} (${g.title}) dengan tepat.",
                    extra = g.meaning,
                    options = (listOf(exJp) + distractors).shuffled(),
                    correct = exJp,
                    pattern = g.pattern,
                    title = g.title,
                    explanation = explanation,
                    type = "correct"
                )
            }
            else -> {
                val sentence = exJp.replace(Regex("[。！？!?]$"), "")
                var chunks = sentence.split(Regex("(?<=[はがをにでへともやの])|(?<=[ますですたい])(?=.)"))
                    .filter { it.isNotEmpty() }
                if (chunks.size < 3 || chunks.size > 7) {
                    val step = kotlin.math.ceil(sentence.length / 5.0).toInt().coerceAtLeast(1)
                    chunks = sentence.chunked(step)
                }
                val ordered = chunks.joinToString("")
                GrammarQuizQuestion(
                    prompt = "Gabungkan bagian berikut menjadi kalimat yang benar. (${g.pattern})",
                    extra = "",
                    options = emptyList(),
                    chunks = chunks.shuffled(),
                    correct = ordered,
                    pattern = g.pattern,
                    title = g.title,
                    explanation = explanation,
                    type = "combine"
                )
            }
        }
    }

    fun generateSession(
        level: String,
        mode: String,
        count: Int,
        grammarBank: List<GrammarItem>,
        customQuestions: List<StudioQuestion>,
        vocabList: List<VocabItem>
    ): List<GrammarQuizQuestion> {
        val bank = grammarBank.filter {
            it.level == level && it.pattern.isNotBlank() && it.meaning.isNotBlank() &&
                it.examples.any { e -> e.jp.isNotBlank() && e.id.isNotBlank() }
        }
        val filteredCustom = customQuestions.filter { q ->
            q.level == level && q.question.isNotBlank() &&
                listOf("A", "B", "C", "D").all { !q.choices[it].isNullOrBlank() } &&
                q.answer in listOf("A", "B", "C", "D") &&
                (mode == "mixed" || q.mode == mode)
        }
        if (bank.isEmpty() && filteredCustom.isEmpty()) return emptyList()

        val target = count.coerceAtMost(30)
        val questions = mutableListOf<GrammarQuizQuestion>()
        val seen = mutableSetOf<String>()

        fun sig(q: GrammarQuizQuestion): String {
            val parts = (q.options.ifEmpty { q.chunks }).sorted().joinToString("|")
            return "${q.type}::${q.prompt}::${q.extra}::${q.correct}::$parts"
        }

        filteredCustom.shuffled().take(target).forEach { item ->
            val choices = listOf("A", "B", "C", "D").map { item.choices[it].orEmpty() }
            val modeLabel = when (item.mode) {
                "particle" -> "Partikel"
                "correct" -> "Koreksi kalimat"
                "combine" -> "Gabungkan kalimat"
                else -> "Soal kustom"
            }
            val q = GrammarQuizQuestion(
                prompt = item.question,
                extra = item.pattern,
                options = choices.shuffled(),
                correct = item.choices[item.answer].orEmpty(),
                pattern = item.pattern.ifBlank { "Soal kustom" },
                title = modeLabel,
                explanation = item.explanation.ifBlank { "Soal dari Question Studio." },
                type = "custom",
                displayMode = item.mode
            )
            if (seen.add(sig(q))) questions.add(q)
        }

        val remaining = target - questions.size
        val genTarget = remaining / 2
        val bankTarget = remaining - genTarget

        fun addFrom(source: String, wanted: Int) {
            var added = 0
            for (pass in 0 until 12) {
                if (added >= wanted) break
                for (g in bank.shuffled()) {
                    if (added >= wanted) break
                    val q = buildQuestion(g, mode, level, bank, vocabList, source) ?: continue
                    if (seen.add(sig(q))) {
                        questions.add(q)
                        added++
                    }
                }
            }
        }

        addFrom("bank", bankTarget)
        addFrom("generator", genTarget)
        if (questions.size < target) addFrom("bank", target - questions.size)

        return questions.shuffled()
    }
}
