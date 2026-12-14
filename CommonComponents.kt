package com.amoreproject.nihongozero.ui.components

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.R
import com.amoreproject.nihongozero.model.AppTab
import com.amoreproject.nihongozero.model.ToastMessage
import com.amoreproject.nihongozero.model.ToastType
import com.amoreproject.nihongozero.ui.theme.CardWhite
import com.amoreproject.nihongozero.ui.theme.HankoBorder
import com.amoreproject.nihongozero.ui.theme.HankoRed
import com.amoreproject.nihongozero.ui.theme.HankoTint
import com.amoreproject.nihongozero.ui.theme.MatchaAccentBorder
import com.amoreproject.nihongozero.ui.theme.MatchaDark
import com.amoreproject.nihongozero.ui.theme.MatchaGreen
import com.amoreproject.nihongozero.ui.theme.MatchaTint
import com.amoreproject.nihongozero.ui.theme.SandSurface
import com.amoreproject.nihongozero.ui.theme.SumiInk
import com.amoreproject.nihongozero.ui.theme.WarmGray
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.ui.theme.WashiBorderStrong
import com.amoreproject.nihongozero.ui.theme.WashiSep

@Composable
fun WashiTopHeader(
    activeTab: AppTab,
    customSubtitle: String? = null,
    onKitsuneClick: () -> Unit,
    onExcelClick: () -> Unit,
    onJsonClick: () -> Unit,
    onAddVocabClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(CardWhite.copy(alpha = 0.96f), WashiBg.copy(alpha = 0.94f))
                )
            )
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .shadow(3.dp, RoundedCornerShape(12.dp), ambientColor = SumiInk.copy(alpha = 0.08f))
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiBorderStrong, RoundedCornerShape(12.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.nihongozero_icon),
                        contentDescription = "NihongoZero",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "日本語ゼロ",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = WarmGray,
                            letterSpacing = 1.sp
                        )
                        Text(text = "•", fontSize = 9.sp, color = WashiBorderStrong)
                        Text(
                            text = "N5—N4",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = MatchaGreen,
                            letterSpacing = 0.8.sp
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(top = 2.dp)
                    ) {
                        val brandText = buildAnnotatedString {
                            withStyle(SpanStyle(color = SumiInk)) { append("Am") }
                            withStyle(
                                SpanStyle(
                                    brush = Brush.linearGradient(
                                        listOf(MatchaDark, MatchaGreen, HankoRed)
                                    )
                                )
                            ) { append("ore愛") }
                        }
                        Text(
                            text = brandText,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-0.5).sp
                        )
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(SandSurface)
                                .border(1.dp, WashiSep, CircleShape)
                                .padding(horizontal = 7.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "PROJECT",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = HankoRed,
                                letterSpacing = 0.8.sp
                            )
                        }
                    }
                }
            }

            Image(
                painter = painterResource(id = R.drawable.kitsune_head),
                contentDescription = "Buka Flashcard",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(54.dp)
                    .clickable(onClick = onKitsuneClick)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = activeTab.title,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SumiInk,
                    lineHeight = 28.sp
                )
                Text(
                    text = customSubtitle ?: activeTab.subtitle,
                    fontSize = 12.sp,
                    color = WarmGray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 3.dp)
                )
            }

            if (activeTab == AppTab.VOCAB) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(HankoTint)
                            .border(1.dp, HankoBorder, CircleShape)
                            .clickable(onClick = onExcelClick)
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = ".xlsx",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = HankoRed
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MatchaTint)
                            .border(1.dp, MatchaAccentBorder, CircleShape)
                            .clickable(onClick = onJsonClick)
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = ".json",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MatchaGreen
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(MatchaGreen)
                            .clickable(onClick = onAddVocabClick),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Add,
                            contentDescription = "Tambah Kosakata",
                            tint = CardWhite,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
    HorizontalDivider(color = WashiSep, thickness = 1.dp)
}

@Composable
fun WashiBottomNavigation(
    activeTab: AppTab,
    onSelectTab: (AppTab) -> Unit
) {
    Surface(
        color = CardWhite.copy(alpha = 0.94f),
        shadowElevation = 8.dp
    ) {
        Column {
            HorizontalDivider(color = WashiSep, thickness = 1.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 4.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val tabs = listOf(
                    AppTab.HOME to "Beranda",
                    AppTab.KANA to "Kana",
                    AppTab.VOCAB to "Kosakata",
                    AppTab.GRAMMAR to "Grammar",
                    AppTab.KANJI to "Kanji",
                    AppTab.LATIHAN to "Latihan",
                    AppTab.FLASHCARD to "Flashcard"
                )
                tabs.forEach { (tab, label) ->
                    val selected = activeTab == tab
                    val tint = if (selected) MatchaGreen else WarmGray
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onSelectTab(tab) }
                            .padding(vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        when (tab) {
                            AppTab.KANA -> Text(
                                text = "あ",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = tint,
                                lineHeight = 20.sp
                            )
                            AppTab.KANJI -> Text(
                                text = "漢",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = tint,
                                lineHeight = 20.sp
                            )
                            else -> {
                                val icon = when (tab) {
                                    AppTab.HOME -> Icons.Outlined.Home
                                    AppTab.VOCAB -> Icons.AutoMirrored.Outlined.MenuBook
                                    AppTab.GRAMMAR -> Icons.Outlined.Description
                                    AppTab.LATIHAN -> Icons.Outlined.CheckBox
                                    else -> Icons.Outlined.Layers
                                }
                                Icon(
                                    imageVector = icon,
                                    contentDescription = label,
                                    tint = tint,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = label,
                            fontSize = 9.5.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = tint,
                            maxLines = 1,
                            overflow = TextOverflow.Clip
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DynamicIslandToast(toast: ToastMessage?) {
    if (toast == null) return
    val dotColor = when (toast.type) {
        ToastType.SUCCESS -> MatchaGreen
        ToastType.WARNING -> HankoRed
        ToastType.INFO -> Color(0xFF9CA3AF)
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(top = 10.dp, start = 16.dp, end = 16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Row(
            modifier = Modifier
                .shadow(10.dp, CircleShape)
                .clip(CircleShape)
                .background(SumiInk.copy(alpha = 0.95f))
                .border(1.dp, CardWhite.copy(alpha = 0.12f), CircleShape)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
            Text(
                text = toast.text,
                color = CardWhite,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun <T> WashiSegmentedControl(
    options: List<Pair<T, String>>,
    selected: T,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(WashiSep.copy(alpha = 0.8f))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        options.forEach { (value, label) ->
            val active = value == selected
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (active) CardWhite else Color.Transparent)
                    .clickable { onSelect(value) }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (active) SumiInk else WarmGray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
