package com.amoreproject.nihongozero.model

enum class AppTab(val title: String, val subtitle: String) {
    HOME("Beranda", "日本語を楽しく学びましょう（にほんごをたのしくまなびましょう）"),
    KANA("Huruf Kana", "Ketuk huruf untuk mendengar pelafalan"),
    VOCAB("Kosakata", "Daftar kata penting JLPT N5 & N4"),
    GRAMMAR("Tata Bahasa", "Pola kalimat dasar & menengah"),
    KANJI("Kanji", "Daftar kanji JLPT N5 & N4"),
    LATIHAN("Latihan", "Pilih kuis dan asah kemampuan bahasa Jepang"),
    FLASHCARD("Flashcard", "Pilih grup berisi 20 kosakata untuk mulai latihan"),
    DATA_STUDIO("Data Studio", "Pusat pengelolaan data NihongoZero")
}

enum class KanaScript { HIRAGANA, KATAKANA }

enum class KanaGroup(val label: String) {
    SEION("Dasar (Seion)"),
    DAKUON("Tenten & Maru"),
    YOON("Kombinasi (Yoon)")
}

data class KanaChar(
    val hiragana: String,
    val katakana: String,
    val romaji: String
)

data class VocabItem(
    val id: String,
    val level: String,
    val category: String,
    val kanji: String,
    val kana: String,
    val romaji: String,
    val meaning: String,
    val exJp: String = "",
    val exId: String = ""
)

data class GrammarExample(
    val jp: String,
    val romaji: String,
    val id: String
)

data class GrammarItem(
    val id: String,
    val level: String,
    val pattern: String,
    val title: String,
    val formula: String,
    val meaning: String,
    val examples: List<GrammarExample>
)

data class KanjiItem(
    val level: String,
    val number: Int,
    val kanji: String,
    val meaning: String,
    val on: String,
    val kun: String,
    val example: String
)

data class MotivationQuote(
    val song: String,
    val jp: String,
    val furigana: String,
    val romaji: String,
    val id: String
)

data class DokkaiParagraph(
    val text: String,
    val translation: String
)

data class DokkaiStory(
    val id: String,
    val title: String,
    val level: String,
    val genre: String,
    val description: String,
    val paragraphs: List<DokkaiParagraph>,
    val updatedAt: String = ""
)

data class StudioQuestion(
    val id: String,
    val level: String,
    val mode: String, // "particle", "correct", "combine"
    val question: String,
    val choices: Map<String, String>,
    val answer: String, // "A", "B", "C", "D"
    val pattern: String = "",
    val explanation: String = "",
    val updatedAt: String = ""
)

enum class PracticeType { KOTOBA, BUNPOU, DOKKAI }

enum class VocabQuizDirection(val label: String, val desc: String) {
    JP_ID("Jepang ke Indonesia", "Lihat kosakata Jepang, pilih artinya"),
    JP_KANA("Jepang ke Kana", "Lihat kanji/kosakata, pilih cara bacanya"),
    ID_JP("Indonesia ke Jepang", "Lihat arti Indonesia, pilih kosakata Jepang")
}

data class VocabQuizQuestion(
    val item: VocabItem,
    val correct: String,
    val options: List<String>
)

data class VocabQuizAnswer(
    val chosen: String,
    val correct: Boolean,
    val answer: String,
    val item: VocabItem
)

data class GrammarQuizQuestion(
    val prompt: String,
    val extra: String,
    val options: List<String>,
    val chunks: List<String> = emptyList(),
    val correct: String,
    val pattern: String,
    val title: String,
    val explanation: String,
    val type: String, // "particle", "correct", "combine", "custom"
    val displayMode: String = ""
)

data class GrammarQuizAnswer(
    val chosen: String,
    val correct: String,
    val ok: Boolean,
    val pattern: String,
    val title: String,
    val explanation: String
)

data class ExcelPreviewResult(
    val validRows: List<VocabItem>,
    val skippedCount: Int,
    val error: String? = null
)

data class ToastMessage(
    val id: Long = System.currentTimeMillis(),
    val text: String,
    val type: ToastType = ToastType.INFO
)

enum class ToastType { INFO, SUCCESS, WARNING }
