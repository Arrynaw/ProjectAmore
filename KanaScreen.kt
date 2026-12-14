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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.model.KanaChar
import com.amoreproject.nihongozero.model.KanaGroup
import com.amoreproject.nihongozero.model.KanaScript
import com.amoreproject.nihongozero.ui.components.WashiSegmentedControl
import com.amoreproject.nihongozero.ui.theme.CardWhite
import com.amoreproject.nihongozero.ui.theme.HankoRed
import com.amoreproject.nihongozero.ui.theme.MatchaGreen
import com.amoreproject.nihongozero.ui.theme.MatchaSoftBorder
import com.amoreproject.nihongozero.ui.theme.MatchaTint
import com.amoreproject.nihongozero.ui.theme.SumiInk
import com.amoreproject.nihongozero.ui.theme.WarmGray
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.ui.theme.WashiSep

@Composable
fun KanaScreen(
    script: KanaScript,
    group: KanaGroup,
    items: List<KanaChar?>,
    quizActive: Boolean,
    quizScore: Int,
    quizTarget: KanaChar?,
    quizOptions: List<String>,
    quizFeedback: String,
    quizFeedbackPositive: Boolean,
    onScriptChange: (KanaScript) -> Unit,
    onGroupChange: (KanaGroup) -> Unit,
    onToggleQuiz: () -> Unit,
    onAnswerQuiz: (String) -> Unit,
    onSpeakChar: (String) -> Unit
) {
    val colCount = if (group == KanaGroup.YOON) 3 else 5
    val rows = items.chunked(colCount)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Segmented Control + Quiz Button
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                WashiSegmentedControl(
                    options = listOf(
                        KanaScript.HIRAGANA to "Hiragana (あ)",
                        KanaScript.KATAKANA to "Katakana (ア)"
                    ),
                    selected = script,
                    onSelect = onScriptChange,
                    modifier = Modifier.weight(1f)
                )

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(MatchaGreen)
                        .clickable(onClick = onToggleQuiz)
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = CardWhite,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = if (quizActive) "Tutup" else "Kuis",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = CardWhite
                    )
                }
            }
        }

        // Mini Quiz Box
        if (quizActive && quizTarget != null) {
            item {
                val targetChar = if (script == KanaScript.HIRAGANA) quizTarget.hiragana else quizTarget.katakana
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "KUIS KILAT KANA",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MatchaGreen,
                            letterSpacing = 0.8.sp
                        )
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MatchaTint)
                                .border(1.dp, MatchaSoftBorder, CircleShape)
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "Skor: $quizScore",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MatchaGreen
                            )
                        }
                    }

                    Text(
                        text = targetChar,
                        fontSize = 54.sp,
                        fontWeight = FontWeight.Black,
                        color = SumiInk
                    )
                    Text(
                        text = "Pilih cara baca (Romaji) yang tepat:",
                        fontSize = 12.sp,
                        color = WarmGray
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        quizOptions.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                pair.forEach { opt ->
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(WashiBg)
                                            .border(1.dp, WashiSep, RoundedCornerShape(12.dp))
                                            .clickable { onAnswerQuiz(opt) }
                                            .padding(vertical = 11.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = opt,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = SumiInk
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Text(
                        text = quizFeedback,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (quizFeedbackPositive) MatchaGreen else HankoRed,
                        modifier = Modifier.height(18.dp)
                    )
                }
            }
        }

        // Group Filter Pills
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KanaGroup.entries.forEach { g ->
                    val active = g == group
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (active) SumiInk else CardWhite)
                            .border(1.dp, if (active) SumiInk else WashiSep, CircleShape)
                            .clickable { onGroupChange(g) }
                            .padding(horizontal = 14.dp, vertical = 7.dp)
                    ) {
                        Text(
                            text = g.label,
                            fontSize = 12.sp,
                            fontWeight = if (active) FontWeight.Bold else FontWeight.SemiBold,
                            color = if (active) CardWhite else WarmGray
                        )
                    }
                }
            }
        }

        // Kana Grid Card
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rows.forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        for (cIdx in 0 until colCount) {
                            val cell = row.getOrNull(cIdx)
                            if (cell == null) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(WashiBg.copy(alpha = 0.6f))
                                )
                            } else {
                                val ch = if (script == KanaScript.HIRAGANA) cell.hiragana else cell.katakana
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(WashiBg)
                                        .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                                        .clickable { onSpeakChar(ch) }
                                        .padding(4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Text(
                                        text = ch,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = SumiInk
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = cell.romaji,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MatchaGreen
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
