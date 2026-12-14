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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.model.KanjiItem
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
fun KanjiScreen(
    allKanji: List<KanjiItem>,
    search: String,
    levelFilter: String,
    onSearchChange: (String) -> Unit,
    onLevelChange: (String) -> Unit,
    onSpeak: (String) -> Unit
) {
    val q = search.trim().lowercase()
    val n5Total = remember(allKanji) { allKanji.count { it.level == "N5" } }
    val n4Total = remember(allKanji) { allKanji.count { it.level == "N4" } }

    val filtered = remember(allKanji, q, levelFilter) {
        allKanji.filter { k ->
            if (levelFilter != "ALL" && k.level != levelFilter) return@filter false
            if (q.isNotEmpty()) {
                val hay = "${k.kanji} ${k.meaning} ${k.on} ${k.kun} ${k.example}".lowercase()
                if (!hay.contains(q)) return@filter false
            }
            true
        }
    }

    val expandedLevels = remember { mutableStateMapOf("N5" to true, "N4" to true) }
    val expandedKanji = remember { mutableStateMapOf<String, Boolean>() }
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
                    text = "Daftar kanji inti untuk belajar JLPT N5 dan N4. Setiap kartu menampilkan arti, bacaan utama Onyomi/Kunyomi, dan contoh kosakata. Ketuk kartu untuk membuka detailnya.",
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = MatchaGreen
                )
            }
        }

        item {
            WashiSearchBar(
                value = search,
                onValueChange = onSearchChange,
                placeholder = "Cari kanji, arti, bacaan, atau contoh..."
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LevelSummaryCard("JLPT N5", n5Total, "kanji", MatchaGreen, Modifier.weight(1f))
                LevelSummaryCard("JLPT N4", n4Total, "kanji", HankoRed, Modifier.weight(1f))
            }
        }

        item {
            WashiSegmentedControl(
                options = listOf("ALL" to "Semua", "N5" to "JLPT N5", "N4" to "JLPT N4"),
                selected = levelFilter,
                onSelect = onLevelChange
            )
        }

        if (filtered.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Kanji tidak ditemukan", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                    Text("Coba kata kunci lain atau pilih level berbeda.", fontSize = 12.sp, color = WarmGray)
                }
            }
        } else {
            activeLevels.forEach { level ->
                val levelItems = filtered.filter { it.level == level }
                if (levelItems.isNotEmpty()) {
                    val totalForLevel = if (level == "N5") n5Total else n4Total
                    val isOpen = expandedLevels[level] ?: true

                    item(key = "kheader_$level") {
                        LevelSectionHeader(
                            level = level,
                            subtitle = "${levelItems.size} dari $totalForLevel kanji",
                            expanded = isOpen,
                            onToggle = { expandedLevels[level] = !isOpen }
                        )
                    }

                    if (isOpen) {
                        val rows = levelItems.withIndex().chunked(2)
                        items(rows, key = { row -> "krow_${level}_${row.first().value.number}" }) { row ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                row.forEach { indexed ->
                                    val k = indexed.value
                                    val key = "${k.level}_${k.number}"
                                    val cardOpen = expandedKanji[key] == true
                                    KanjiCard(
                                        displayIndex = indexed.index + 1,
                                        item = k,
                                        expanded = cardOpen,
                                        onToggle = { expandedKanji[key] = !cardOpen },
                                        onSpeak = { onSpeak(k.kanji) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (row.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KanjiCard(
    displayIndex: Int,
    item: KanjiItem,
    expanded: Boolean,
    onToggle: () -> Unit,
    onSpeak: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(CardWhite)
            .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
            .clickable(onClick = onToggle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = item.kanji,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = SumiInk,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(44.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${item.level} · $displayIndex",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = WarmGray
                )
                Text(
                    text = item.meaning,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = SumiInk,
                    lineHeight = 15.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (expanded) "Tutup detail" else "Buka detail",
                    fontSize = 10.sp,
                    color = WarmGray,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .padding(bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                KanjiReadingBox("ONYOMI 音読み", item.on.ifBlank { "—" }, WashiBg, MatchaGreen)
                KanjiReadingBox("KUNYOMI 訓読み", item.kun.ifBlank { "—" }, WashiBg, MatchaGreen)
                KanjiReadingBox("CONTOH KOSAKATA", item.example.ifBlank { "—" }, MatchaTint, SumiInk)
                Text(
                    text = "▶ Dengarkan",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = MatchaGreen,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable(onClick = onSpeak)
                        .padding(vertical = 2.dp)
                )
            }
        }
    }
}

@Composable
private fun KanjiReadingBox(
    label: String,
    value: String,
    bg: androidx.compose.ui.graphics.Color,
    valueColor: androidx.compose.ui.graphics.Color
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(bg)
            .padding(8.dp)
    ) {
        Text(text = label, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = WarmGray)
        Text(
            text = value,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = valueColor,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}
