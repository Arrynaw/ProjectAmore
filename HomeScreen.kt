package com.amoreproject.nihongozero.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.R
import com.amoreproject.nihongozero.model.AppTab
import com.amoreproject.nihongozero.model.MotivationQuote
import com.amoreproject.nihongozero.model.VocabItem
import com.amoreproject.nihongozero.ui.theme.CardWhite
import com.amoreproject.nihongozero.ui.theme.HankoBorder
import com.amoreproject.nihongozero.ui.theme.HankoDark
import com.amoreproject.nihongozero.ui.theme.HankoMutedText
import com.amoreproject.nihongozero.ui.theme.HankoRed
import com.amoreproject.nihongozero.ui.theme.HankoTint
import com.amoreproject.nihongozero.ui.theme.MatchaBorderDark
import com.amoreproject.nihongozero.ui.theme.MatchaGreen
import com.amoreproject.nihongozero.ui.theme.MatchaLightText
import com.amoreproject.nihongozero.ui.theme.MatchaSoftBorder
import com.amoreproject.nihongozero.ui.theme.MatchaSubtleText
import com.amoreproject.nihongozero.ui.theme.MatchaTint
import com.amoreproject.nihongozero.ui.theme.SandSurface
import com.amoreproject.nihongozero.ui.theme.SumiBody
import com.amoreproject.nihongozero.ui.theme.SumiInk
import com.amoreproject.nihongozero.ui.theme.WarmGray
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.ui.theme.WashiSep
import kotlin.math.roundToInt

@Composable
fun HomeScreen(
    vocabList: List<VocabItem>,
    masteredIds: Set<String>,
    grammarCount: Int,
    quote: MotivationQuote,
    quoteIndex: Int,
    quoteTotal: Int,
    onSwitchTab: (AppTab) -> Unit,
    onPrevQuote: () -> Unit,
    onNextQuote: () -> Unit,
    onRandomQuote: () -> Unit,
    onSpeakQuote: () -> Unit,
    onOpenAddVocab: () -> Unit,
    onOpenDataStudio: () -> Unit
) {
    val total = vocabList.size
    val mastered = vocabList.count { it.id in masteredIds }
    val unmastered = (total - mastered).coerceAtLeast(0)
    val overallPct = if (total > 0) ((mastered * 100f) / total).roundToInt() else 0

    val n5List = vocabList.filter { it.level == "N5" }
    val n5Mastered = n5List.count { it.id in masteredIds }
    val n5Pct = if (n5List.isNotEmpty()) ((n5Mastered * 100f) / n5List.size).roundToInt() else 0

    val n4List = vocabList.filter { it.level == "N4" }
    val n4Mastered = n4List.count { it.id in masteredIds }
    val n4Pct = if (n4List.isNotEmpty()) ((n4Mastered * 100f) / n4List.size).roundToInt() else 0

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Bento Top Row: Mastery + Flashcard CTA
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Mastery Card (weight 7)
                Column(
                    modifier = Modifier
                        .weight(7f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(24.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(24.dp))
                        .padding(16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                text = "PENGUASAAN",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = WarmGray,
                                letterSpacing = 1.4.sp
                            )
                            Row(
                                verticalAlignment = Alignment.Bottom,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                modifier = Modifier.padding(top = 2.dp)
                            ) {
                                Text(
                                    text = "$overallPct%",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumiInk
                                )
                                Text(
                                    text = "total",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = WarmGray,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(HankoTint)
                                .border(1.dp, HankoRed.copy(alpha = 0.4f), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "学",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = HankoRed
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        LevelProgressBar("JLPT N5", n5Pct, MatchaGreen, MatchaTint)
                        LevelProgressBar("JLPT N4", n4Pct, HankoRed, HankoTint)
                    }
                }

                // Flashcard CTA Card (weight 5)
                Box(
                    modifier = Modifier
                        .weight(5f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(24.dp))
                        .background(MatchaGreen)
                        .border(1.dp, MatchaBorderDark, RoundedCornerShape(24.dp))
                        .clickable { onSwitchTab(AppTab.FLASHCARD) }
                        .padding(16.dp)
                ) {
                    Text(
                        text = "練",
                        fontSize = 58.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = CardWhite.copy(alpha = 0.08f),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = 8.dp, y = 14.dp)
                    )

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CardWhite.copy(alpha = 0.15f))
                                .border(1.dp, CardWhite.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Layers,
                                contentDescription = null,
                                tint = CardWhite,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Column(modifier = Modifier.padding(top = 14.dp)) {
                            Text(
                                text = "MULAI SESI",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MatchaLightText,
                                letterSpacing = 0.8.sp
                            )
                            Text(
                                text = "Flashcard",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = CardWhite,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                            Text(
                                text = "$unmastered belum hafal",
                                fontSize = 11.sp,
                                color = MatchaSubtleText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 3.dp)
                            )
                        }
                    }
                }
            }
        }

        // 2. BABYMETAL Quote Card + Chibi Suzuka Nakamoto
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(26.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(26.dp))
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .clip(CircleShape)
                                .background(HankoTint)
                                .border(1.dp, HankoBorder, CircleShape)
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "🦊 ${quote.song}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = HankoRed,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(SandSurface)
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "${quoteIndex + 1} / $quoteTotal",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = WarmGray
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        QuoteCircleBtn(WashiBg, WashiSep, SumiInk, Icons.Outlined.ChevronLeft, onPrevQuote)
                        QuoteCircleBtn(MatchaTint, MatchaSoftBorder, MatchaGreen, Icons.AutoMirrored.Outlined.VolumeUp, onSpeakQuote)
                        QuoteCircleBtn(HankoTint, HankoBorder, HankoRed, Icons.Outlined.Shuffle, onRandomQuote)
                        QuoteCircleBtn(WashiBg, WashiSep, SumiInk, Icons.Outlined.ChevronRight, onNextQuote)
                    }
                }

                HorizontalDivider(color = SandSurface, thickness = 1.dp)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = quote.furigana,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MatchaGreen
                        )
                        Text(
                            text = "「${quote.jp}」",
                            fontSize = 21.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SumiInk,
                            lineHeight = 28.sp
                        )
                        Text(
                            text = quote.romaji,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontStyle = FontStyle.Italic,
                            color = HankoRed
                        )
                        Text(
                            text = "“${quote.id}”",
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = SumiBody,
                            lineHeight = 19.sp,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = R.drawable.nihongozero_chibi),
                            contentDescription = "Chibi Suzuka Nakamoto",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .width(118.dp)
                                .height(134.dp)
                        )
                        Box(
                            modifier = Modifier
                                .offset(y = (-4).dp)
                                .clip(CircleShape)
                                .background(HankoTint)
                                .border(1.dp, HankoBorder, CircleShape)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "SU-METAL",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = HankoRed,
                                letterSpacing = 0.8.sp
                            )
                        }
                    }
                }
            }
        }

        // 3. Three Material Shortcut Bento Cards
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                BentoShortcutCard(
                    modifier = Modifier.weight(1f),
                    title = "Kosakata",
                    subtitle = "$total kata",
                    iconBg = MatchaTint,
                    iconBorder = MatchaSoftBorder,
                    iconContent = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.MenuBook,
                            contentDescription = null,
                            tint = MatchaGreen,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    onClick = { onSwitchTab(AppTab.VOCAB) }
                )
                BentoShortcutCard(
                    modifier = Modifier.weight(1f),
                    title = "Grammar",
                    subtitle = "$grammarCount pola",
                    iconBg = HankoTint,
                    iconBorder = HankoBorder,
                    iconContent = {
                        Icon(
                            imageVector = Icons.Outlined.Description,
                            contentDescription = null,
                            tint = HankoRed,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    onClick = { onSwitchTab(AppTab.GRAMMAR) }
                )
                BentoShortcutCard(
                    modifier = Modifier.weight(1f),
                    title = "Huruf Kana",
                    subtitle = "Hiragana/Kata",
                    iconBg = SandSurface,
                    iconBorder = WashiSep,
                    iconContent = {
                        Text(
                            text = "あ",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SumiInk
                        )
                    },
                    onClick = { onSwitchTab(AppTab.KANA) }
                )
            }
        }

        // 4. Add Vocab Shortcut
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(WashiBg)
                        .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                        .clickable(onClick = onOpenAddVocab)
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "＋", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = HankoRed)
                    Text(text = "Tambah Kosakata", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                }
            }
        }

        // 5. Data Studio Entry Banner
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(HankoTint)
                    .border(1.dp, Color(0xFFF0C9C3), RoundedCornerShape(20.dp))
                    .clickable(onClick = onOpenDataStudio)
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(13.dp))
                        .background(CardWhite)
                        .border(1.dp, HankoBorder, RoundedCornerShape(13.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🛠️", fontSize = 18.sp)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Data Studio",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = HankoDark
                    )
                    Text(
                        text = "Kelola bank soal serta impor dan ekspor data",
                        fontSize = 11.sp,
                        color = HankoMutedText
                    )
                }
                Text(text = "›", fontSize = 20.sp, color = HankoRed)
            }
        }
    }
}

@Composable
private fun LevelProgressBar(
    label: String,
    pct: Int,
    barColor: Color,
    trackColor: Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = barColor)
            Text(text = "$pct%", fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = WarmGray)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape)
                .background(trackColor)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth((pct / 100f).coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(barColor)
            )
        }
    }
}

@Composable
private fun QuoteCircleBtn(
    bg: Color,
    border: Color,
    tint: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(28.dp)
            .clip(CircleShape)
            .background(bg)
            .border(1.dp, border, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(15.dp))
    }
}

@Composable
private fun BentoShortcutCard(
    modifier: Modifier,
    title: String,
    subtitle: String,
    iconBg: Color,
    iconBorder: Color,
    iconContent: @Composable () -> Unit,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(CardWhite)
            .border(1.dp, WashiSep, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(11.dp))
                .background(iconBg)
                .border(1.dp, iconBorder, RoundedCornerShape(11.dp)),
            contentAlignment = Alignment.Center
        ) {
            iconContent()
        }
        Column {
            Text(text = title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SumiInk)
            Text(
                text = subtitle,
                fontSize = 10.5.sp,
                color = WarmGray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}
