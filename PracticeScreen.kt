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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.model.DokkaiStory
import com.amoreproject.nihongozero.model.GrammarItem
import com.amoreproject.nihongozero.model.PracticeType
import com.amoreproject.nihongozero.model.VocabItem
import com.amoreproject.nihongozero.model.VocabQuizDirection
import com.amoreproject.nihongozero.ui.components.RubyText
import com.amoreproject.nihongozero.ui.theme.CardWhite
import com.amoreproject.nihongozero.ui.theme.HankoBorder
import com.amoreproject.nihongozero.ui.theme.HankoRed
import com.amoreproject.nihongozero.ui.theme.HankoTint
import com.amoreproject.nihongozero.ui.theme.MatchaGreen
import com.amoreproject.nihongozero.ui.theme.MatchaSoftBorder
import com.amoreproject.nihongozero.ui.theme.MatchaTint
import com.amoreproject.nihongozero.ui.theme.SandSurface
import com.amoreproject.nihongozero.ui.theme.SumiBody
import com.amoreproject.nihongozero.ui.theme.SumiInk
import com.amoreproject.nihongozero.ui.theme.WarmGray
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.ui.theme.WashiSep
import com.amoreproject.nihongozero.viewmodel.NihongoUiState
import kotlin.math.roundToInt

@Composable
fun PracticeScreen(
    state: NihongoUiState,
    allGrammar: List<GrammarItem>,
    onSwitchPracticeType: (PracticeType) -> Unit,
    onVqLevelChange: (String) -> Unit,
    onVqDirectionChange: (VocabQuizDirection) -> Unit,
    onVqCountChange: (Int) -> Unit,
    onVqFuriganaChange: (Boolean) -> Unit,
    onStartVocabQuiz: () -> Unit,
    onAnswerVocabQuiz: (Int) -> Unit,
    onResetVocabQuiz: () -> Unit,
    onGqModeChange: (String) -> Unit,
    onGqLevelChange: (String) -> Unit,
    onGqCountChange: (Int) -> Unit,
    onStartGrammarQuiz: () -> Unit,
    onToggleGrammarChunk: (Int) -> Unit,
    onSubmitGrammarOrder: () -> Unit,
    onAnswerGrammarOption: (Int) -> Unit,
    onResetGrammarQuiz: () -> Unit,
    onOpenDokkaiStory: (DokkaiStory) -> Unit,
    onCloseDokkaiReader: () -> Unit,
    onDokkaiFuriganaChange: (Boolean) -> Unit,
    onDokkaiTranslationChange: (Boolean) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Top 3-way Switcher
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
                .padding(5.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            val items = listOf(
                Triple(PracticeType.KOTOBA, "Kuis Kotoba", MatchaGreen),
                Triple(PracticeType.BUNPOU, "Kuis Bunpou", HankoRed),
                Triple(PracticeType.DOKKAI, "Dokkai", MatchaGreen)
            )
            items.forEach { (type, label, activeBg) ->
                val selected = state.practiceType == type
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (selected) activeBg else Color.Transparent)
                        .clickable { onSwitchPracticeType(type) }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (selected) CardWhite else WarmGray
                    )
                }
            }
        }

        Box(modifier = Modifier.weight(1f)) {
            when (state.practiceType) {
                PracticeType.KOTOBA -> when (state.vqScreen) {
                    "PLAY" -> KotobaQuizPlay(
                        state = state,
                        onExit = onResetVocabQuiz,
                        onToggleFurigana = onVqFuriganaChange,
                        onAnswer = onAnswerVocabQuiz
                    )
                    "RESULT" -> KotobaQuizResult(
                        state = state,
                        onReset = onResetVocabQuiz
                    )
                    else -> KotobaQuizSetup(
                        level = state.vqLevel,
                        direction = state.vqDirection,
                        count = state.vqCount,
                        onLevelChange = onVqLevelChange,
                        onDirectionChange = onVqDirectionChange,
                        onCountChange = onVqCountChange,
                        onStart = onStartVocabQuiz
                    )
                }

                PracticeType.BUNPOU -> when (state.gqScreen) {
                    "PLAY" -> BunpouQuizPlay(
                        state = state,
                        onExit = onResetGrammarQuiz,
                        onToggleChunk = onToggleGrammarChunk,
                        onSubmitOrder = onSubmitGrammarOrder,
                        onAnswerOption = onAnswerGrammarOption
                    )
                    "RESULT" -> BunpouQuizResult(
                        state = state,
                        onReset = onResetGrammarQuiz
                    )
                    else -> {
                        val bankCount = remember(allGrammar, state.gqLevel) {
                            allGrammar.count { it.level == state.gqLevel }
                        }
                        BunpouQuizSetup(
                            mode = state.gqMode,
                            level = state.gqLevel,
                            count = state.gqCount,
                            bankCount = bankCount,
                            onModeChange = onGqModeChange,
                            onLevelChange = onGqLevelChange,
                            onCountChange = onGqCountChange,
                            onStart = onStartGrammarQuiz
                        )
                    }
                }

                PracticeType.DOKKAI -> {
                    val active = state.activeDokkaiStory
                    if (active == null) {
                        DokkaiLibraryView(
                            stories = state.dokkaiStories,
                            onOpenStory = onOpenDokkaiStory
                        )
                    } else {
                        DokkaiReaderView(
                            story = active,
                            showFurigana = state.dokkaiShowFurigana,
                            showTranslation = state.dokkaiShowTranslation,
                            onBack = onCloseDokkaiReader,
                            onFuriganaChange = onDokkaiFuriganaChange,
                            onTranslationChange = onDokkaiTranslationChange
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// 1. KOTOBA QUIZ
// ==========================================
@Composable
private fun KotobaQuizSetup(
    level: String,
    direction: VocabQuizDirection,
    count: Int,
    onLevelChange: (String) -> Unit,
    onDirectionChange: (VocabQuizDirection) -> Unit,
    onCountChange: (Int) -> Unit,
    onStart: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hero Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MatchaGreen)
                .padding(20.dp)
        ) {
            Text(
                text = "問",
                fontSize = 96.sp,
                fontWeight = FontWeight.Black,
                color = CardWhite.copy(alpha = 0.1f),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 8.dp, y = (-16).dp)
            )
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "NIHONGZERO · PRACTICE",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = CardWhite.copy(alpha = 0.65f),
                    letterSpacing = 1.4.sp
                )
                Text(text = "Kuis Kosakata", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = CardWhite)
                Text(
                    text = "Uji ingatan kosakata Jepangmu. Pilih level dan mode latihan sebelum mulai.",
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = CardWhite.copy(alpha = 0.78f)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(CardWhite.copy(alpha = 0.12f))
                        .border(1.dp, CardWhite.copy(alpha = 0.18f), CircleShape)
                        .padding(horizontal = 12.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(Color(0xFFD9A69B)))
                    Text(text = "JLPT N5 · N4", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = CardWhite)
                }
            }
        }

        // 01 Level
        SetupSectionCard(title = "01 · Pilih Level", subtitle = "Tingkat kesulitan") {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                QuizChoiceCard(
                    selected = level == "N5",
                    onClick = { onLevelChange("N5") },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("N5", fontSize = 18.sp, fontWeight = FontWeight.Black, color = if (level == "N5") MatchaGreen else SumiInk)
                    Text("Dasar · Pemula", fontSize = 10.sp, color = WarmGray)
                }
                QuizChoiceCard(
                    selected = level == "N4",
                    onClick = { onLevelChange("N4") },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("N4", fontSize = 18.sp, fontWeight = FontWeight.Black, color = if (level == "N4") MatchaGreen else SumiInk)
                    Text("Menengah · Lanjutan dasar", fontSize = 10.sp, color = WarmGray)
                }
            }
        }

        // 02 Direction
        SetupSectionCard(title = "02 · Arah Bahasa", subtitle = "Pilih jenis soal") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                val dirs = listOf(
                    Triple(VocabQuizDirection.JP_ID, "語", MatchaTint to MatchaGreen),
                    Triple(VocabQuizDirection.JP_KANA, "あ", HankoTint to HankoRed),
                    Triple(VocabQuizDirection.ID_JP, "あ→", SandSurface to SumiInk)
                )
                dirs.forEach { (dir, badge, colors) ->
                    val active = direction == dir
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(15.dp))
                            .background(if (active) MatchaTint.copy(alpha = 0.45f) else CardWhite)
                            .border(if (active) 1.5.dp else 1.dp, if (active) MatchaGreen else WashiSep, RoundedCornerShape(15.dp))
                            .clickable { onDirectionChange(dir) }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(11.dp))
                                .background(colors.first),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = badge, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = colors.second)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = dir.label, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                            Text(text = dir.desc, fontSize = 10.5.sp, color = WarmGray)
                        }
                        Text(text = "›", fontSize = 16.sp, color = WarmGray)
                    }
                }
            }
        }

        // 03 Count
        SetupSectionCard(title = "03 · Jumlah Soal", subtitle = "Per sesi") {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(10, 20, 30).forEach { c ->
                    val active = count == c
                    QuizChoiceCard(
                        selected = active,
                        onClick = { onCountChange(c) },
                        modifier = Modifier.weight(1f),
                        center = true
                    ) {
                        Text("$c", fontSize = 20.sp, fontWeight = FontWeight.Black, color = if (active) MatchaGreen else SumiInk)
                        Text("Soal", fontSize = 10.sp, color = WarmGray)
                    }
                }
            }
        }

        Button(
            onClick = onStart,
            colors = ButtonDefaults.buttonColors(containerColor = MatchaGreen, contentColor = CardWhite),
            shape = RoundedCornerShape(17.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(text = "Mulai Kuis →", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun KotobaQuizPlay(
    state: NihongoUiState,
    onExit: () -> Unit,
    onToggleFurigana: (Boolean) -> Unit,
    onAnswer: (Int) -> Unit
) {
    val q = state.vqQuestions.getOrNull(state.vqIndex) ?: return
    val progress = if (state.vqQuestions.isNotEmpty()) state.vqIndex.toFloat() / state.vqQuestions.size else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "← Pengaturan",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = WarmGray,
                modifier = Modifier.clickable(onClick = onExit)
            )
            Text(
                text = "${state.vqIndex + 1} / ${state.vqQuestions.size}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MatchaGreen
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape)
                .background(WashiSep)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress.coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(MatchaGreen)
            )
        }

        // Furigana toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(15.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(15.dp))
                .clickable { onToggleFurigana(!state.vqShowFurigana) }
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = "Furigana", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                Text(text = "Tampilkan cara baca kanji", fontSize = 10.5.sp, color = WarmGray)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = state.vqShowFurigana,
                    onCheckedChange = onToggleFurigana,
                    colors = CheckboxDefaults.colors(checkedColor = MatchaGreen),
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = if (state.vqShowFurigana) "Sembunyikan" else "Tampilkan",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MatchaGreen
                )
            }
        }

        // Prompt Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(24.dp))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = state.vqDirection.label.uppercase(),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = WarmGray,
                letterSpacing = 1.4.sp
            )
            if (state.vqDirection == VocabQuizDirection.ID_JP) {
                Text(
                    text = q.item.meaning,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Black,
                    color = SumiInk,
                    textAlign = TextAlign.Center
                )
                Text(text = "Pilih kosakata dalam bahasa Jepang", fontSize = 13.sp, color = WarmGray)
            } else {
                val rubyRaw = if (state.vqShowFurigana && q.item.kana.isNotBlank() && q.item.kanji != q.item.kana) {
                    "${q.item.kanji}(${q.item.kana})"
                } else {
                    q.item.kanji
                }
                RubyText(
                    rawText = rubyRaw,
                    showFurigana = state.vqShowFurigana && q.item.kanji != q.item.kana,
                    fontSize = 36.sp,
                    furiganaSize = 12.sp,
                    fontWeight = FontWeight.Black
                )
            }
        }

        // Options
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            q.options.forEachIndexed { idx, opt ->
                val chosenIdx = state.vqSelectedOption
                val isCorrectOpt = opt == q.correct
                val isChosen = chosenIdx == idx
                val (bg, border, textColor) = when {
                    chosenIdx == null -> Triple(CardWhite, WashiSep, SumiInk)
                    isCorrectOpt -> Triple(MatchaTint, MatchaGreen, MatchaGreen)
                    isChosen && !isCorrectOpt -> Triple(HankoTint, HankoRed, HankoRed)
                    else -> Triple(CardWhite, WashiSep, WarmGray)
                }

                val matchedOptionItem: VocabItem? = if (state.vqDirection == VocabQuizDirection.ID_JP && state.vqShowFurigana) {
                    state.vocabList.firstOrNull { it.kanji == opt && it.level == state.vqLevel }
                } else null

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(15.dp))
                        .background(bg)
                        .border(1.5.dp, border, RoundedCornerShape(15.dp))
                        .clickable(enabled = chosenIdx == null) { onAnswer(idx) }
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(RoundedCornerShape(9.dp))
                            .background(SandSurface),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = ('A' + idx).toString(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = WarmGray
                        )
                    }
                    if (matchedOptionItem != null && matchedOptionItem.kana != opt) {
                        RubyText(
                            rawText = "$opt(${matchedOptionItem.kana})",
                            showFurigana = true,
                            fontSize = 15.sp,
                            furiganaSize = 9.sp,
                            textColor = textColor,
                            fontWeight = FontWeight.SemiBold
                        )
                    } else {
                        Text(text = opt, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = textColor)
                    }
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = "Pilih satu jawaban yang benar", fontSize = 10.5.sp, color = WarmGray)
            Text(text = "${state.vqAnswers.size} dijawab", fontSize = 10.5.sp, color = WarmGray)
        }
        val footerStatus = when {
            state.vqSelectedOption != null -> {
                val chosen = q.options[state.vqSelectedOption]
                if (chosen == q.correct) "✓ Benar!" else "Jawaban: ${q.correct}"
            }
            state.vqIndex == state.vqQuestions.lastIndex -> "Pilih jawaban untuk melihat hasil"
            else -> "Pilih jawaban untuk lanjut otomatis"
        }
        Text(
            text = footerStatus,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = WarmGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun KotobaQuizResult(
    state: NihongoUiState,
    onReset: () -> Unit
) {
    val total = state.vqQuestions.size.coerceAtLeast(1)
    val wrong = total - state.vqScore
    val pct = ((state.vqScore * 100f) / total).roundToInt()
    val caption = when {
        pct >= 80 -> "Mantap! Penguasaan kosakatamu kuat."
        pct >= 60 -> "Bagus! Sedikit lagi makin lancar."
        else -> "Terus latihan, pelan-pelan pasti hafal."
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(MatchaGreen)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("SESI SELESAI", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = CardWhite.copy(alpha = 0.7f), letterSpacing = 1.6.sp)
                Text("お疲れ様！", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = CardWhite)
                Text("${state.vqScore}/$total", fontSize = 44.sp, fontWeight = FontWeight.Black, color = CardWhite, modifier = Modifier.padding(vertical = 4.dp))
                Text(caption, fontSize = 12.sp, color = CardWhite.copy(alpha = 0.8f))
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Jawaban benar", fontSize = 12.sp, color = WarmGray)
                    Text("${state.vqScore}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Jawaban salah", fontSize = 12.sp, color = WarmGray)
                    Text("$wrong", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = HankoRed)
                }
                HorizontalDivider(color = WashiSep)
                state.vqAnswers.forEachIndexed { idx, a ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(13.dp))
                            .background(WashiBg)
                            .padding(12.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${idx + 1}. ${a.item.kanji}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                            Text(
                                text = if (a.correct) "Benar" else "Belum tepat",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (a.correct) MatchaGreen else HankoRed
                            )
                        }
                        Text("${a.item.kana} · ${a.item.meaning}", fontSize = 11.5.sp, color = WarmGray, modifier = Modifier.padding(top = 3.dp))
                        if (!a.correct) {
                            Text("Jawaban: ${a.answer}", fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = MatchaGreen, modifier = Modifier.padding(top = 3.dp))
                        }
                    }
                }
            }
        }

        item {
            Button(
                onClick = onReset,
                colors = ButtonDefaults.buttonColors(containerColor = MatchaGreen, contentColor = CardWhite),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text("Kembali ke Pengaturan", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}

// ==========================================
// 2. BUNPOU QUIZ
// ==========================================
@Composable
private fun BunpouQuizSetup(
    mode: String,
    level: String,
    count: Int,
    bankCount: Int,
    onModeChange: (String) -> Unit,
    onLevelChange: (String) -> Unit,
    onCountChange: (Int) -> Unit,
    onStart: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(HankoTint)
                .border(1.dp, HankoBorder, RoundedCornerShape(24.dp))
                .padding(20.dp)
        ) {
            Text(
                text = "文",
                fontSize = 96.sp,
                fontWeight = FontWeight.Black,
                color = HankoRed.copy(alpha = 0.1f),
                modifier = Modifier.align(Alignment.TopEnd).offset(x = 6.dp, y = (-16).dp)
            )
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("NIHONGOZERO · BUNPOU", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = HankoRed, letterSpacing = 1.4.sp)
                Text("Kuis Grammar", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
                Text(
                    "Latih pemahaman pola tata bahasa dari seluruh daftar Bunpou di aplikasi.",
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = WarmGray
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Pilih mode latihan", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
            val modes = listOf(
                Triple("particle", "01 · Partikel", "Pilih partikel yang paling tepat untuk melengkapi kalimat."),
                Triple("correct", "02 · Koreksi kalimat", "Temukan kalimat yang sudah diperbaiki dengan benar."),
                Triple("combine", "03 · Gabungkan kalimat", "Susun bagian kalimat menjadi satu kalimat yang alami."),
                Triple("mixed", "04 · Campuran", "Tiga tipe soal diacak dalam satu sesi.")
            )
            modes.forEach { (id, title, desc) ->
                val active = mode == id
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(15.dp))
                        .background(if (active) HankoTint else CardWhite)
                        .border(1.5.dp, if (active) HankoRed else WashiSep, RoundedCornerShape(15.dp))
                        .clickable { onModeChange(id) }
                        .padding(12.dp)
                ) {
                    Text(title, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = if (active) HankoRed else SumiInk)
                    Text(desc, fontSize = 10.5.sp, color = WarmGray, modifier = Modifier.padding(top = 3.dp))
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Level JLPT", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
                Text("$bankCount pola tersedia", fontSize = 10.5.sp, color = WarmGray)
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("N5" to "Dasar", "N4" to "Menengah").forEach { (lvl, sub) ->
                    val active = level == lvl
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(13.dp))
                            .background(if (active) HankoTint else CardWhite)
                            .border(1.5.dp, if (active) HankoRed else WashiSep, RoundedCornerShape(13.dp))
                            .clickable { onLevelChange(lvl) }
                            .padding(12.dp)
                    ) {
                        Text(lvl, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = if (active) HankoRed else SumiInk)
                        Text(sub, fontSize = 10.5.sp, color = WarmGray)
                    }
                }
            }

            Text("Jumlah soal", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk, modifier = Modifier.padding(top = 4.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(10, 20, 30).forEach { c ->
                    val active = count == c
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(13.dp))
                            .background(if (active) HankoTint else CardWhite)
                            .border(1.5.dp, if (active) HankoRed else WashiSep, RoundedCornerShape(13.dp))
                            .clickable { onCountChange(c) }
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("$c", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = if (active) HankoRed else SumiInk)
                        Text("Soal", fontSize = 10.5.sp, color = WarmGray)
                    }
                }
            }
        }

        Button(
            onClick = onStart,
            colors = ButtonDefaults.buttonColors(containerColor = HankoRed, contentColor = CardWhite),
            shape = RoundedCornerShape(17.dp),
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Mulai Kuis Bunpou →", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun BunpouQuizPlay(
    state: NihongoUiState,
    onExit: () -> Unit,
    onToggleChunk: (Int) -> Unit,
    onSubmitOrder: () -> Unit,
    onAnswerOption: (Int) -> Unit
) {
    val q = state.gqQuestions.getOrNull(state.gqIndex) ?: return
    val progress = if (state.gqQuestions.isNotEmpty()) state.gqIndex.toFloat() / state.gqQuestions.size else 0f
    val modeLabel = when (if (q.type == "custom") q.displayMode else q.type) {
        "particle" -> "PARTIKEL"
        "correct" -> "KOREKSI KALIMAT"
        "combine" -> "GABUNGKAN KALIMAT"
        else -> "BUNPOU"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("← Pengaturan", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = WarmGray, modifier = Modifier.clickable(onClick = onExit))
            Text("${state.gqIndex + 1} / ${state.gqQuestions.size}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = HankoRed)
        }

        Box(modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape).background(WashiSep)) {
            Box(modifier = Modifier.fillMaxWidth(progress.coerceIn(0f, 1f)).fillMaxHeight().clip(CircleShape).background(HankoRed))
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(modeLabel, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = WarmGray, letterSpacing = 1.4.sp)
            Text(q.prompt, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = SumiInk, textAlign = TextAlign.Center, lineHeight = 22.sp)
            if (q.extra.isNotBlank()) {
                Text(q.extra, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = SumiInk, textAlign = TextAlign.Center, lineHeight = 28.sp)
            }
        }

        if (q.type == "combine") {
            val built = state.gqSelectedChunks.joinToString("") { q.chunks[it] }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(WashiBg)
                    .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                    .padding(14.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = built.ifBlank { "Susunan kalimat akan muncul di sini" },
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (built.isBlank()) WarmGray else SumiInk,
                    textAlign = TextAlign.Center
                )
            }
            Text(
                text = "Ketuk potongan untuk menambahkan. Ketuk lagi untuk membatalkan.",
                fontSize = 10.5.sp,
                color = WarmGray,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                q.chunks.withIndex().chunked(2).forEach { pair ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        pair.forEach { (idx, chunk) ->
                            val picked = idx in state.gqSelectedChunks
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (picked) MatchaTint else CardWhite)
                                    .border(1.5.dp, if (picked) MatchaGreen else WashiSep, RoundedCornerShape(12.dp))
                                    .clickable(enabled = state.gqChosenValue == null) { onToggleChunk(idx) }
                                    .padding(12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = chunk,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (picked) MatchaGreen.copy(alpha = 0.55f) else SumiInk
                                )
                            }
                        }
                        if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            Button(
                onClick = onSubmitOrder,
                enabled = state.gqChosenValue == null,
                colors = ButtonDefaults.buttonColors(containerColor = MatchaGreen, contentColor = CardWhite),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(46.dp)
            ) {
                Text("Periksa susunan", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                q.options.forEachIndexed { idx, opt ->
                    val chosenVal = state.gqChosenValue
                    val ok = chosenVal == q.correct
                    val (bg, border, txtColor) = when {
                        chosenVal == null -> Triple(CardWhite, WashiSep, SumiInk)
                        opt == q.correct -> Triple(MatchaTint, MatchaGreen, MatchaGreen)
                        opt == chosenVal && !ok -> Triple(HankoTint, HankoRed, HankoRed)
                        else -> Triple(CardWhite, WashiSep, WarmGray)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(bg)
                            .border(1.5.dp, border, RoundedCornerShape(14.dp))
                            .clickable(enabled = chosenVal == null) { onAnswerOption(idx) }
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${'A' + idx}. $opt",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = txtColor
                        )
                    }
                }
            }
        }

        Text(
            text = state.gqFeedback,
            fontSize = 11.sp,
            color = WarmGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun BunpouQuizResult(
    state: NihongoUiState,
    onReset: () -> Unit
) {
    val total = state.gqQuestions.size.coerceAtLeast(1)
    val wrong = total - state.gqScore
    val pct = ((state.gqScore * 100f) / total).roundToInt()
    val caption = when {
        pct >= 80 -> "Mantap! Pemahaman Bunpou kamu kuat."
        pct >= 60 -> "Bagus! Terus latih pola yang masih keliru."
        else -> "Jangan menyerah, baca ulang materi lalu coba lagi."
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(MatchaGreen)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("BUNPOU · SESI SELESAI", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = CardWhite.copy(alpha = 0.7f), letterSpacing = 1.6.sp)
                Text("よくできました！", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = CardWhite)
                Text("${state.gqScore}/$total", fontSize = 44.sp, fontWeight = FontWeight.Black, color = CardWhite, modifier = Modifier.padding(vertical = 4.dp))
                Text(caption, fontSize = 12.sp, color = CardWhite.copy(alpha = 0.8f), textAlign = TextAlign.Center)
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Benar", fontSize = 12.sp, color = WarmGray)
                    Text("${state.gqScore}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Salah", fontSize = 12.sp, color = WarmGray)
                    Text("$wrong", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = HankoRed)
                }
                HorizontalDivider(color = WashiSep)
                state.gqAnswers.forEachIndexed { idx, a ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(13.dp))
                            .background(WashiBg)
                            .padding(12.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${idx + 1}. ${a.pattern} · ${a.title}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk, modifier = Modifier.weight(1f))
                            Text(
                                text = if (a.ok) "Benar" else "Belum tepat",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (a.ok) MatchaGreen else HankoRed
                            )
                        }
                        if (!a.ok) {
                            Text("Jawaban: ${a.correct}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = SumiInk, modifier = Modifier.padding(top = 4.dp))
                        }
                        Text(a.explanation, fontSize = 11.5.sp, lineHeight = 17.sp, color = SumiBody, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }
        }

        item {
            Button(
                onClick = onReset,
                colors = ButtonDefaults.buttonColors(containerColor = MatchaGreen, contentColor = CardWhite),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text("Kembali ke Pengaturan", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}

// ==========================================
// 3. DOKKAI LIBRARY & READER
// ==========================================
@Composable
private fun DokkaiLibraryView(
    stories: List<DokkaiStory>,
    onOpenStory: (DokkaiStory) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(MatchaGreen)
                    .padding(20.dp)
            ) {
                Text(
                    text = "読",
                    fontSize = 96.sp,
                    fontWeight = FontWeight.Black,
                    color = CardWhite.copy(alpha = 0.1f),
                    modifier = Modifier.align(Alignment.TopEnd).offset(x = 6.dp, y = (-16).dp)
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("NIHONGZERO · READING", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = CardWhite.copy(alpha = 0.65f), letterSpacing = 1.4.sp)
                    Text("Dokkai Library", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = CardWhite)
                    Text("Pilih cerita yang ingin kamu baca. Fokus membaca, tanpa kuis.", fontSize = 12.sp, color = CardWhite.copy(alpha = 0.8f))
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Koleksi Bacaan", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
                Text("${stories.size} bacaan", fontSize = 11.sp, color = WarmGray)
            }
        }

        if (stories.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(20.dp))
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("本", fontSize = 36.sp, color = MatchaGreen)
                    Text("Library masih kosong", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                    Text("Tambahkan cerita melalui Data Studio.", fontSize = 12.sp, color = WarmGray)
                }
            }
        } else {
            items(stories, key = { it.id }) { s ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
                        .clickable { onOpenStory(s) }
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MatchaTint),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("読", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(s.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                        Text(
                            text = "${s.level} · ${s.genre.ifBlank { "Umum" }} · ${s.paragraphs.size} paragraf",
                            fontSize = 10.5.sp,
                            color = WarmGray,
                            modifier = Modifier.padding(top = 3.dp)
                        )
                        if (s.description.isNotBlank()) {
                            Text(
                                text = s.description,
                                fontSize = 11.sp,
                                color = WarmGray,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    }
                    Text("›", fontSize = 18.sp, color = WarmGray)
                }
            }
        }
    }
}

@Composable
private fun DokkaiReaderView(
    story: DokkaiStory,
    showFurigana: Boolean,
    showTranslation: Boolean,
    onBack: () -> Unit,
    onFuriganaChange: (Boolean) -> Unit,
    onTranslationChange: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "← Kembali ke Library",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = WarmGray,
            modifier = Modifier.clickable(onClick = onBack)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "${story.level} · ${story.genre.ifBlank { "Dokkai" }}".uppercase(),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = HankoRed,
                letterSpacing = 1.3.sp
            )
            Text(story.title, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
            if (story.description.isNotBlank()) {
                Text(story.description, fontSize = 12.sp, color = WarmGray)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { onFuriganaChange(!showFurigana) }) {
                Checkbox(checked = showFurigana, onCheckedChange = onFuriganaChange, colors = CheckboxDefaults.colors(checkedColor = MatchaGreen))
                Text("Furigana", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = SumiInk)
            }
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { onTranslationChange(!showTranslation) }) {
                Checkbox(checked = showTranslation, onCheckedChange = onTranslationChange, colors = CheckboxDefaults.colors(checkedColor = MatchaGreen))
                Text("Terjemahan", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = SumiInk)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            story.paragraphs.forEachIndexed { idx, p ->
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    RubyText(
                        rawText = p.text,
                        showFurigana = showFurigana,
                        fontSize = 19.sp,
                        furiganaSize = 10.sp
                    )
                    if (showTranslation && p.translation.isNotBlank()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 2.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(2.dp)
                                    .height(22.dp)
                                    .background(MatchaSoftBorder)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = p.translation,
                                fontSize = 13.5.sp,
                                lineHeight = 20.sp,
                                color = WarmGray
                            )
                        }
                    }
                }
                if (idx < story.paragraphs.lastIndex) {
                    HorizontalDivider(color = WashiSep)
                }
            }
        }
    }
}

@Composable
private fun SetupSectionCard(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(CardWhite)
            .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
            Text(text = subtitle, fontSize = 10.5.sp, color = WarmGray)
        }
        content()
    }
}

@Composable
private fun QuizChoiceCard(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    center: Boolean = false,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(15.dp))
            .background(if (selected) MatchaTint else CardWhite)
            .border(1.5.dp, if (selected) MatchaGreen else WashiSep, RoundedCornerShape(15.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = if (center) Alignment.CenterHorizontally else Alignment.Start
    ) {
        content()
    }
}
