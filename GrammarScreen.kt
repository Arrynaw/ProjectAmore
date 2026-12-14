package com.amoreproject.nihongozero.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.model.GrammarItem
import com.amoreproject.nihongozero.ui.components.WashiSegmentedControl
import com.amoreproject.nihongozero.ui.theme.CardWhite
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

@Composable
fun GrammarScreen(
    allGrammar: List<GrammarItem>,
    search: String,
    levelFilter: String,
    onSearchChange: (String) -> Unit,
    onLevelChange: (String) -> Unit,
    onSpeak: (String) -> Unit
) {
    val q = search.trim().lowercase()
    val n5Total = remember(allGrammar) { allGrammar.count { it.level == "N5" } }
    val n4Total = remember(allGrammar) { allGrammar.count { it.level == "N4" } }

    val filtered = remember(allGrammar, q, levelFilter) {
        allGrammar.filter { g ->
            if (levelFilter != "ALL" && g.level != levelFilter) return@filter false
            if (q.isNotEmpty()) {
                val hay = buildString {
                    append(g.pattern).append(' ')
                    append(g.title).append(' ')
                    append(g.meaning).append(' ')
                    append(g.formula).append(' ')
                    g.examples.forEach { e ->
                        append(e.jp).append(' ').append(e.romaji).append(' ').append(e.id).append(' ')
                    }
                }.lowercase()
                if (!hay.contains(q)) return@filter false
            }
            true
        }
    }

    val expandedLevels = remember { mutableStateMapOf("N5" to true, "N4" to true) }
    val expandedCards = remember { mutableStateMapOf<String, Boolean>() }
    val activeLevels = if (levelFilter == "ALL") listOf("N5", "N4") else listOf(levelFilter)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(MatchaTint)
                    .border(1.dp, MatchaSoftBorder, RoundedCornerShape(14.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Materi grammar terstruktur per level. Buka/tutup tiap pola untuk melihat rumus, penjelasan, dan contoh. Jumlah total ditampilkan di bawah.",
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = MatchaGreen
                )
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                WashiSearchBar(
                    value = search,
                    onValueChange = onSearchChange,
                    placeholder = "Cari pola grammar (~tai, ~te imasu, dll)..."
                )
                WashiSegmentedControl(
                    options = listOf("ALL" to "Semua", "N5" to "JLPT N5", "N4" to "JLPT N4"),
                    selected = levelFilter,
                    onSelect = onLevelChange
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LevelSummaryCard("JLPT N5", n5Total, "pola", MatchaGreen, Modifier.weight(1f))
                LevelSummaryCard("JLPT N4", n4Total, "pola", HankoRed, Modifier.weight(1f))
            }
        }

        if (filtered.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Pola grammar tidak ditemukan", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                    Text("Coba kata kunci atau filter level lain.", fontSize = 12.sp, color = WarmGray)
                }
            }
        } else {
            activeLevels.forEach { level ->
                val levelItems = filtered.filter { it.level == level }
                if (levelItems.isNotEmpty()) {
                    val totalForLevel = if (level == "N5") n5Total else n4Total
                    val isLevelOpen = expandedLevels[level] ?: true

                    item(key = "header_$level") {
                        LevelSectionHeader(
                            level = level,
                            subtitle = "${levelItems.size} dari $totalForLevel pola",
                            expanded = isLevelOpen,
                            onToggle = { expandedLevels[level] = !isLevelOpen }
                        )
                    }

                    if (isLevelOpen) {
                        itemsIndexed(levelItems, key = { _, g -> g.id }) { idx, g ->
                            val isCardOpen = expandedCards[g.id] == true
                            GrammarCard(
                                index = idx + 1,
                                item = g,
                                expanded = isCardOpen,
                                onToggle = { expandedCards[g.id] = !isCardOpen },
                                onSpeak = onSpeak
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LevelSummaryCard(
    label: String,
    count: Int,
    unit: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(13.dp))
            .background(CardWhite)
            .border(1.dp, WashiSep, RoundedCornerShape(13.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        Text(text = label, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = WarmGray)
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(top = 2.dp)
        ) {
            Text(text = "$count", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = accent)
            Text(text = unit, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = accent, modifier = Modifier.padding(bottom = 3.dp))
        }
    }
}

@Composable
fun LevelSectionHeader(
    level: String,
    subtitle: String,
    expanded: Boolean,
    onToggle: () -> Unit
) {
    val badgeBg = if (level == "N5") MatchaTint else HankoTint
    val badgeText = if (level == "N5") MatchaGreen else HankoRed
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardWhite)
            .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
            .clickable(onClick = onToggle)
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(badgeBg)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(text = "JLPT $level", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = badgeText)
            }
            Text(text = subtitle, fontSize = 12.sp, color = WarmGray)
        }
        Icon(
            imageVector = if (expanded) Icons.Outlined.KeyboardArrowDown else Icons.Outlined.ChevronRight,
            contentDescription = null,
            tint = WarmGray,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
private fun GrammarCard(
    index: Int,
    item: GrammarItem,
    expanded: Boolean,
    onToggle: () -> Unit,
    onSpeak: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(CardWhite)
            .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onToggle)
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${item.level} · $index",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = WarmGray
                )
                Text(
                    text = item.pattern,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SumiInk,
                    modifier = Modifier.padding(top = 2.dp)
                )
                Text(
                    text = item.title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MatchaGreen,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
            Icon(
                imageVector = if (expanded) Icons.Outlined.KeyboardArrowDown else Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = WarmGray,
                modifier = Modifier.size(18.dp)
            )
        }

        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp)
                    .padding(bottom = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(WashiBg)
                        .border(1.dp, WashiSep, RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = item.formula,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        color = SumiInk
                    )
                }

                Text(
                    text = item.meaning,
                    fontSize = 12.5.sp,
                    lineHeight = 19.sp,
                    color = SumiBody
                )

                HorizontalDivider(color = SandSurface)

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    item.examples.forEach { ex ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(WashiBg.copy(alpha = 0.75f))
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = ex.jp, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                                Text(
                                    text = ex.romaji,
                                    fontSize = 11.sp,
                                    fontStyle = FontStyle.Italic,
                                    color = MatchaGreen,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                                Text(
                                    text = ex.id,
                                    fontSize = 11.5.sp,
                                    color = WarmGray,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(MatchaTint)
                                    .clickable { onSpeak(ex.jp) },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Outlined.VolumeUp,
                                    contentDescription = "Dengar Kalimat",
                                    tint = MatchaGreen,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
