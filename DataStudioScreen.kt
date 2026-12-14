package com.amoreproject.nihongozero.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.model.DokkaiStory
import com.amoreproject.nihongozero.model.StudioQuestion
import com.amoreproject.nihongozero.ui.theme.CardWhite
import com.amoreproject.nihongozero.ui.theme.HankoBorder
import com.amoreproject.nihongozero.ui.theme.HankoDark
import com.amoreproject.nihongozero.ui.theme.HankoRed
import com.amoreproject.nihongozero.ui.theme.HankoTint
import com.amoreproject.nihongozero.ui.theme.MatchaGreen
import com.amoreproject.nihongozero.ui.theme.MatchaSoftBorder
import com.amoreproject.nihongozero.ui.theme.MatchaTint
import com.amoreproject.nihongozero.ui.theme.SandSurface
import com.amoreproject.nihongozero.ui.theme.SumiInk
import com.amoreproject.nihongozero.ui.theme.WarmGray
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.ui.theme.WashiBorderStrong
import com.amoreproject.nihongozero.ui.theme.WashiSep

@Composable
fun DataStudioScreen(
    studioQuestions: List<StudioQuestion>,
    studioFilterLevel: String,
    dokkaiStories: List<DokkaiStory>,
    onBackHome: () -> Unit,
    onOpenImportExcel: () -> Unit,
    onExportVocabExcel: () -> Unit,
    onImportVocabJson: () -> Unit,
    onExportVocabJson: () -> Unit,
    onFilterLevelChange: (String) -> Unit,
    onSaveStudioQuestion: (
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
    ) -> Boolean,
    onDeleteStudioQuestion: (String) -> Unit,
    onExportQuestionsJson: () -> Unit,
    onImportQuestionsJson: () -> Unit,
    onSaveDokkaiStory: (
        editingId: String?,
        title: String,
        level: String,
        genre: String,
        description: String,
        jpText: String,
        translationText: String
    ) -> Boolean,
    onDeleteDokkaiStory: (String) -> Unit,
    onExportDokkaiJson: () -> Unit,
    onImportDokkaiJson: () -> Unit
) {
    // Studio Question Editor State
    var showQsEditor by remember { mutableStateOf(false) }
    var qsEditingId by remember { mutableStateOf<String?>(null) }
    var qsLevel by remember { mutableStateOf("N5") }
    var qsMode by remember { mutableStateOf("particle") }
    var qsQuestion by remember { mutableStateOf("") }
    var qsChoiceA by remember { mutableStateOf("") }
    var qsChoiceB by remember { mutableStateOf("") }
    var qsChoiceC by remember { mutableStateOf("") }
    var qsChoiceD by remember { mutableStateOf("") }
    var qsAnswer by remember { mutableStateOf("A") }
    var qsPattern by remember { mutableStateOf("") }
    var qsExplanation by remember { mutableStateOf("") }

    // Dokkai Story Editor State
    var showDkEditor by remember { mutableStateOf(false) }
    var dkEditingId by remember { mutableStateOf<String?>(null) }
    var dkTitle by remember { mutableStateOf("") }
    var dkLevel by remember { mutableStateOf("N5") }
    var dkGenre by remember { mutableStateOf("") }
    var dkDesc by remember { mutableStateOf("") }
    var dkJpText by remember { mutableStateOf("") }
    var dkTransText by remember { mutableStateOf("") }

    val n5QCount = studioQuestions.count { it.level == "N5" }
    val n4QCount = studioQuestions.count { it.level == "N4" }
    val shownQuestions = remember(studioQuestions, studioFilterLevel) {
        studioQuestions.filter { studioFilterLevel == "ALL" || it.level == studioFilterLevel }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("NIHONGZERO · TOOLS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = HankoRed, letterSpacing = 1.3.sp)
                    Text("Data Studio", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
                    Text("Pusat pengelolaan data NihongoZero.", fontSize = 12.sp, color = WarmGray)
                }
                Text(
                    text = "← Beranda",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = WarmGray,
                    modifier = Modifier.clickable(onClick = onBackHome)
                )
            }
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(HankoTint)
                    .border(1.dp, HankoBorder, RoundedCornerShape(16.dp))
                    .padding(12.dp)
            ) {
                Text(
                    text = "Semua fitur pengelolaan data dikumpulkan di sini. Data tersimpan di perangkat ini.",
                    fontSize = 12.sp,
                    color = Color(0xFF8F3025)
                )
            }
        }

        // BAGIAN 01: DATA KOTOBA
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("BAGIAN 01", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MatchaGreen, letterSpacing = 1.2.sp)
                Text("📚 Data Kotoba", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                Text("Impor atau ekspor kosakata. Contoh kalimat Jepang dan Indonesia ikut tersimpan.", fontSize = 11.5.sp, color = WarmGray)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StudioBtn("Import Excel", WashiBg, WashiSep, SumiInk, onOpenImportExcel, Modifier.weight(1f))
                    StudioBtn("Export Excel", MatchaTint, MatchaSoftBorder, MatchaGreen, onExportVocabExcel, Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StudioBtn("Import JSON", WashiBg, WashiSep, SumiInk, onImportVocabJson, Modifier.weight(1f))
                    StudioBtn("Export JSON", MatchaTint, MatchaSoftBorder, MatchaGreen, onExportVocabJson, Modifier.weight(1f))
                }
            }
        }

        // BAGIAN 02: BANK SOAL BUNPOU
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(WashiBg)
                    .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("BAGIAN 02", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = HankoRed, letterSpacing = 1.2.sp)
                Text("📝 Bank Soal Bunpou", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = HankoDark)
                Text("Tambah, edit, impor, dan ekspor soal latihan.", fontSize = 11.5.sp, color = WarmGray)

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatBox("Total soal", "${studioQuestions.size}", Modifier.weight(1f))
                    StatBox("Level N5 / N4", "$n5QCount / $n4QCount", Modifier.weight(1f))
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StudioBtn(
                        text = "＋ Tambah Soal",
                        bg = MatchaGreen,
                        border = MatchaGreen,
                        textColor = CardWhite,
                        onClick = {
                            qsEditingId = null
                            qsLevel = "N5"
                            qsMode = "particle"
                            qsQuestion = ""
                            qsChoiceA = ""
                            qsChoiceB = ""
                            qsChoiceC = ""
                            qsChoiceD = ""
                            qsAnswer = "A"
                            qsPattern = ""
                            qsExplanation = ""
                            showQsEditor = true
                        },
                        modifier = Modifier.weight(1f)
                    )
                    StudioBtn("Export JSON", CardWhite, WashiSep, SumiInk, onExportQuestionsJson, Modifier.weight(1f))
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiBorderStrong, RoundedCornerShape(12.dp))
                        .clickable(onClick = onImportQuestionsJson)
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Import bank soal (JSON)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                }
            }
        }

        // Question Editor Card (if open)
        if (showQsEditor) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (qsEditingId == null) "Tambah soal" else "Edit soal", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                        Text(qsEditingId ?: "ID akan dibuat otomatis", fontSize = 10.5.sp, color = WarmGray)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        LabeledDropdown("Level", qsLevel, listOf("N5" to "N5", "N4" to "N4"), { qsLevel = it }, Modifier.weight(1f))
                        LabeledDropdown(
                            "Mode",
                            qsMode,
                            listOf("particle" to "Partikel", "correct" to "Koreksi Kalimat", "combine" to "Gabungkan Kalimat"),
                            { qsMode = it },
                            Modifier.weight(1f)
                        )
                    }
                    StudioTextField("Pertanyaan", qsQuestion, { qsQuestion = it }, "Tulis pertanyaan...", minLines = 2)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StudioTextField("Pilihan A", qsChoiceA, { qsChoiceA = it }, "Pilihan A", modifier = Modifier.weight(1f))
                        StudioTextField("Pilihan B", qsChoiceB, { qsChoiceB = it }, "Pilihan B", modifier = Modifier.weight(1f))
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StudioTextField("Pilihan C", qsChoiceC, { qsChoiceC = it }, "Pilihan C", modifier = Modifier.weight(1f))
                        StudioTextField("Pilihan D", qsChoiceD, { qsChoiceD = it }, "Pilihan D", modifier = Modifier.weight(1f))
                    }
                    LabeledDropdown("Jawaban benar", qsAnswer, listOf("A" to "A", "B" to "B", "C" to "C", "D" to "D"), { qsAnswer = it })
                    StudioTextField("Pola Bunpou", qsPattern, { qsPattern = it }, "Contoh: ～てから")
                    StudioTextField("Pembahasan", qsExplanation, { qsExplanation = it }, "Penjelasan jawaban...", minLines = 2)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                if (onSaveStudioQuestion(qsEditingId, qsLevel, qsMode, qsQuestion, qsChoiceA, qsChoiceB, qsChoiceC, qsChoiceD, qsAnswer, qsPattern, qsExplanation)) {
                                    showQsEditor = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MatchaGreen, contentColor = CardWhite),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Simpan Soal", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                        StudioBtn("Batal", SandSurface, WashiSep, SumiInk, { showQsEditor = false })
                    }
                }
            }
        }

        // BAGIAN 03: LIBRARY DOKKAI
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFFF4F8F5))
                    .border(1.dp, MatchaSoftBorder, RoundedCornerShape(18.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("BAGIAN 03", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MatchaGreen, letterSpacing = 1.2.sp)
                Text("📖 Library Dokkai", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                Text("Kelola cerita bacaan. Format furigana: tulis 漢字(かんじ) pada teks Jepang.", fontSize = 11.5.sp, color = WarmGray)
                HorizontalDivider(color = Color(0xFFC8D9CE))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatBox("Total bacaan", "${dokkaiStories.size}", Modifier.weight(1f))
                    StatBox("Format", "JSON", Modifier.weight(1f))
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StudioBtn(
                        text = "＋ Tambah Cerita",
                        bg = MatchaGreen,
                        border = MatchaGreen,
                        textColor = CardWhite,
                        onClick = {
                            dkEditingId = null
                            dkTitle = ""
                            dkLevel = "N5"
                            dkGenre = ""
                            dkDesc = ""
                            dkJpText = ""
                            dkTransText = ""
                            showDkEditor = true
                        },
                        modifier = Modifier.weight(1f)
                    )
                    StudioBtn("Export JSON", CardWhite, WashiSep, SumiInk, onExportDokkaiJson, Modifier.weight(1f))
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiBorderStrong, RoundedCornerShape(12.dp))
                        .clickable(onClick = onImportDokkaiJson)
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Import Library Dokkai (JSON)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                }

                if (showDkEditor) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(CardWhite)
                            .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(if (dkEditingId == null) "Tambah cerita" else "Edit cerita", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                            Text("Tutup", fontSize = 12.sp, color = WarmGray, modifier = Modifier.clickable { showDkEditor = false })
                        }
                        StudioTextField("Judul cerita", dkTitle, { dkTitle = it }, "Contoh: 私の休日")
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LabeledDropdown(
                                "Level",
                                dkLevel,
                                listOf("N5", "N4", "N3", "N2", "N1", "Umum").map { it to it },
                                { dkLevel = it },
                                Modifier.weight(1f)
                            )
                            StudioTextField("Genre", dkGenre, { dkGenre = it }, "Kehidupan sehari-hari", modifier = Modifier.weight(1f))
                        }
                        StudioTextField("Deskripsi", dkDesc, { dkDesc = it }, "", minLines = 2)
                        StudioTextField(
                            "Teks Jepang + furigana",
                            dkJpText,
                            { dkJpText = it },
                            "私(わたし)は毎朝(まいあさ)七時(しちじ)に起(お)きます。",
                            minLines = 4
                        )
                        Text("Satu paragraf per baris. Furigana ditulis setelah kanji dalam tanda kurung.", fontSize = 10.sp, color = WarmGray)
                        StudioTextField("Terjemahan Indonesia", dkTransText, { dkTransText = it }, "Saya bangun pukul tujuh setiap pagi.", minLines = 3)
                        Button(
                            onClick = {
                                if (onSaveDokkaiStory(dkEditingId, dkTitle, dkLevel, dkGenre, dkDesc, dkJpText, dkTransText)) {
                                    showDkEditor = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MatchaGreen, contentColor = CardWhite),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Simpan Cerita", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Dokkai Stories List in Studio
                if (dokkaiStories.isEmpty()) {
                    Text(
                        "Belum ada cerita. Tambahkan cerita pertamamu.",
                        fontSize = 12.sp,
                        color = WarmGray,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        dokkaiStories.forEach { s ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(CardWhite)
                                    .border(1.dp, WashiSep, RoundedCornerShape(12.dp))
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(s.title, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                                    Text("${s.level} · ${s.genre.ifBlank { "Umum" }}", fontSize = 10.5.sp, color = WarmGray)
                                }
                                Text(
                                    text = "Edit",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MatchaGreen,
                                    modifier = Modifier.clickable {
                                        dkEditingId = s.id
                                        dkTitle = s.title
                                        dkLevel = s.level
                                        dkGenre = s.genre
                                        dkDesc = s.description
                                        dkJpText = s.paragraphs.joinToString("\n") { it.text }
                                        dkTransText = s.paragraphs.joinToString("\n") { it.translation }
                                        showDkEditor = true
                                    }
                                )
                                Text(
                                    text = "Hapus",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = HankoRed,
                                    modifier = Modifier.clickable { onDeleteDokkaiStory(s.id) }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Studio Question List Filter & Header
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilterDropdownChip(
                    selectedValue = studioFilterLevel,
                    options = listOf("ALL" to "Semua level", "N5" to "N5", "N4" to "N4"),
                    onSelect = onFilterLevelChange,
                    modifier = Modifier.width(140.dp)
                )
                Text("Daftar bank soal", fontSize = 12.sp, color = WarmGray)
            }
        }

        if (shownQuestions.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Belum ada soal. Tekan “Tambah Soal” untuk mulai.", fontSize = 12.sp, color = WarmGray)
                }
            }
        } else {
            items(shownQuestions, key = { it.id }) { q ->
                val modeName = when (q.mode) {
                    "particle" -> "Partikel"
                    "correct" -> "Koreksi"
                    "combine" -> "Gabungkan"
                    else -> q.mode
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${q.id} · ${q.level} · $modeName", fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = HankoRed)
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                "Edit",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MatchaGreen,
                                modifier = Modifier.clickable {
                                    qsEditingId = q.id
                                    qsLevel = q.level
                                    qsMode = q.mode
                                    qsQuestion = q.question
                                    qsChoiceA = q.choices["A"].orEmpty()
                                    qsChoiceB = q.choices["B"].orEmpty()
                                    qsChoiceC = q.choices["C"].orEmpty()
                                    qsChoiceD = q.choices["D"].orEmpty()
                                    qsAnswer = q.answer
                                    qsPattern = q.pattern
                                    qsExplanation = q.explanation
                                    showQsEditor = true
                                }
                            )
                            Text(
                                "Hapus",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = HankoRed,
                                modifier = Modifier.clickable { onDeleteStudioQuestion(q.id) }
                            )
                        }
                    }
                    Text(q.question, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                    Text("Jawaban: ${q.answer} · ${q.choices[q.answer].orEmpty()}", fontSize = 11.5.sp, color = WarmGray)
                    if (q.pattern.isNotBlank()) {
                        Text("Pola: ${q.pattern}", fontSize = 11.5.sp, color = SumiInk)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatBox(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(CardWhite)
            .border(1.dp, WashiSep, RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Text(label, fontSize = 10.5.sp, color = WarmGray)
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
    }
}

@Composable
private fun StudioBtn(
    text: String,
    bg: Color,
    border: Color,
    textColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = textColor)
    }
}

@Composable
private fun StudioTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    minLines: Int = 1
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = SumiInk)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(WashiBg)
                .border(1.dp, WashiSep, RoundedCornerShape(10.dp))
                .padding(10.dp)
        ) {
            if (value.isEmpty() && placeholder.isNotEmpty()) {
                Text(placeholder, fontSize = 13.sp, color = WarmGray.copy(alpha = 0.65f))
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                minLines = minLines,
                textStyle = TextStyle(fontSize = 13.sp, color = SumiInk),
                cursorBrush = SolidColor(MatchaGreen),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun LabeledDropdown(
    label: String,
    selected: String,
    options: List<Pair<String, String>>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var open by remember { mutableStateOf(false) }
    val current = options.firstOrNull { it.first == selected }?.second ?: selected
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = SumiInk)
        Box {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(WashiBg)
                    .border(1.dp, WashiSep, RoundedCornerShape(10.dp))
                    .clickable { open = true }
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(current, fontSize = 13.sp, color = SumiInk)
                Text("⌄", fontSize = 12.sp, color = WarmGray)
            }
            DropdownMenu(expanded = open, onDismissRequest = { open = false }, containerColor = CardWhite) {
                options.forEach { (v, l) ->
                    DropdownMenuItem(
                        text = { Text(l, fontWeight = if (v == selected) FontWeight.Bold else FontWeight.Normal) },
                        onClick = {
                            open = false
                            onSelect(v)
                        }
                    )
                }
            }
        }
    }
}
