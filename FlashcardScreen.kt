package com.amoreproject.nihongozero.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.Autorenew
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.model.VocabItem
import com.amoreproject.nihongozero.ui.theme.CardWhite
import com.amoreproject.nihongozero.ui.theme.FlashcardBackEnd
import com.amoreproject.nihongozero.ui.theme.FlashcardBackMid
import com.amoreproject.nihongozero.ui.theme.FlashcardBackStart
import com.amoreproject.nihongozero.ui.theme.GoldReading
import com.amoreproject.nihongozero.ui.theme.HankoBorder
import com.amoreproject.nihongozero.ui.theme.HankoRed
import com.amoreproject.nihongozero.ui.theme.HankoTint
import com.amoreproject.nihongozero.ui.theme.MatchaAccentBorder
import com.amoreproject.nihongozero.ui.theme.MatchaGreen
import com.amoreproject.nihongozero.ui.theme.MatchaSoftBorder
import com.amoreproject.nihongozero.ui.theme.MatchaSubtleText
import com.amoreproject.nihongozero.ui.theme.MatchaTint
import com.amoreproject.nihongozero.ui.theme.SumiBody
import com.amoreproject.nihongozero.ui.theme.SumiInk
import com.amoreproject.nihongozero.ui.theme.WarmGray
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.ui.theme.WashiSep
import kotlin.math.ceil
import kotlin.math.roundToInt

private const val FC_GROUP_SIZE = 20

@Composable
fun FlashcardScreen(
    basePool: List<VocabItem>,
    masteredIds: Set<String>,
    deckFilter: String,
    selectedGroup: Int?,
    deck: List<VocabItem>,
    currentIndex: Int,
    flipped: Boolean,
    showFurigana: Boolean,
    showRomaji: Boolean,
    onDeckFilterChange: (String) -> Unit,
    onSelectGroup: (Int) -> Unit,
    onBackToGroups: () -> Unit,
    onFlipCard: () -> Unit,
    onPrevCard: () -> Unit,
    onNextCard: () -> Unit,
    onShuffleCards: () -> Unit,
    onSpeak: (String) -> Unit,
    onShowFuriganaChange: (Boolean) -> Unit,
    onShowRomajiChange: (Boolean) -> Unit,
    onMarkStatus: (Boolean) -> Unit
) {
    // Remembered outside the picker/arena branch so scrolling position persists when returning from Arena.
    val gridState = rememberLazyGridState()

    if (selectedGroup == null) {
        FlashcardGroupPicker(
            gridState = gridState,
            basePool = basePool,
            masteredIds = masteredIds,
            deckFilter = deckFilter,
            onDeckFilterChange = onDeckFilterChange,
            onSelectGroup = onSelectGroup
        )
    } else {
        FlashcardArena(
            selectedGroup = selectedGroup,
            deck = deck,
            currentIndex = currentIndex,
            flipped = flipped,
            masteredIds = masteredIds,
            showFurigana = showFurigana,
            showRomaji = showRomaji,
            onBackToGroups = onBackToGroups,
            onFlipCard = onFlipCard,
            onPrevCard = onPrevCard,
            onNextCard = onNextCard,
            onShuffleCards = onShuffleCards,
            onSpeak = onSpeak,
            onShowFuriganaChange = onShowFuriganaChange,
            onShowRomajiChange = onShowRomajiChange,
            onMarkStatus = onMarkStatus
        )
    }
}

@Composable
private fun FlashcardGroupPicker(
    gridState: androidx.compose.foundation.lazy.grid.LazyGridState,
    basePool: List<VocabItem>,
    masteredIds: Set<String>,
    deckFilter: String,
    onDeckFilterChange: (String) -> Unit,
    onSelectGroup: (Int) -> Unit
) {
    val totalGroups = if (basePool.isEmpty()) 0 else ceil(basePool.size / FC_GROUP_SIZE.toDouble()).toInt()
    val deckOptions = listOf(
        "ALL" to "Semua (N5 & N4)",
        "N5" to "Khusus JLPT N5",
        "N4" to "Khusus JLPT N4",
        "UNMASTERED" to "Belum Hafal"
    )
    var menuOpen by remember { mutableStateOf(false) }
    val selectedLabel = deckOptions.firstOrNull { it.first == deckFilter }?.second ?: "Semua (N5 & N4)"

    LazyVerticalGrid(
        state = gridState,
        columns = GridCells.Adaptive(minSize = 165.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Filter Deck", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                Box {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(MatchaTint)
                            .border(1.dp, MatchaSoftBorder, RoundedCornerShape(10.dp))
                            .clickable { menuOpen = true }
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(text = selectedLabel, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                        Icon(Icons.Outlined.KeyboardArrowDown, contentDescription = null, tint = MatchaGreen, modifier = Modifier.size(16.dp))
                    }
                    DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }, containerColor = CardWhite) {
                        deckOptions.forEach { (value, label) ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = label,
                                        fontWeight = if (value == deckFilter) FontWeight.Bold else FontWeight.Normal,
                                        color = if (value == deckFilter) MatchaGreen else SumiInk
                                    )
                                },
                                onClick = {
                                    menuOpen = false
                                    onDeckFilterChange(value)
                                }
                            )
                        }
                    }
                }
            }
        }

        if (totalGroups == 0) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(22.dp))
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Tidak ada kosakata pada filter ini", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                    Text("Coba ganti pilihan filter deck di atas.", fontSize = 12.sp, color = WarmGray)
                }
            }
        } else {
            items(totalGroups, key = { it }) { g ->
                val start = g * FC_GROUP_SIZE
                val end = (start + FC_GROUP_SIZE).coerceAtMost(basePool.size)
                val groupCards = basePool.subList(start, end)
                val masteredCount = groupCards.count { it.id in masteredIds }
                val pct = if (groupCards.isNotEmpty()) ((masteredCount * 100f) / groupCards.size).roundToInt() else 0
                val isDone = pct == 100
                val preview = groupCards.take(3).joinToString(" • ") { it.kanji.ifBlank { it.kana } }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(CardWhite)
                        .border(1.dp, if (isDone) MatchaAccentBorder else WashiSep, RoundedCornerShape(22.dp))
                        .clickable { onSelectGroup(g) }
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(text = "Grup ${g + 1}", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = SumiInk)
                                Box(
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(WashiBg)
                                        .border(1.dp, WashiSep, CircleShape)
                                        .padding(horizontal = 7.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "#${start + 1}–${start + groupCards.size}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = WarmGray
                                    )
                                }
                            }
                            Text(
                                text = preview,
                                fontSize = 12.sp,
                                color = WarmGray,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(if (isDone) MatchaGreen else MatchaTint)
                                .padding(horizontal = 9.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "$pct%",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isDone) CardWhite else MatchaGreen
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(CircleShape)
                                .background(WashiBg)
                                .border(0.5.dp, WashiSep, CircleShape)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth((pct / 100f).coerceIn(0f, 1f))
                                    .fillMaxHeight()
                                    .clip(CircleShape)
                                    .background(MatchaGreen)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "${groupCards.size} kosakata", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = WarmGray)
                            Text(text = "Mulai →", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FlashcardArena(
    selectedGroup: Int,
    deck: List<VocabItem>,
    currentIndex: Int,
    flipped: Boolean,
    masteredIds: Set<String>,
    showFurigana: Boolean,
    showRomaji: Boolean,
    onBackToGroups: () -> Unit,
    onFlipCard: () -> Unit,
    onPrevCard: () -> Unit,
    onNextCard: () -> Unit,
    onShuffleCards: () -> Unit,
    onSpeak: (String) -> Unit,
    onShowFuriganaChange: (Boolean) -> Unit,
    onShowRomajiChange: (Boolean) -> Unit,
    onMarkStatus: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(18.dp))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(WashiBg)
                    .border(1.dp, WashiSep, RoundedCornerShape(10.dp))
                    .clickable(onClick = onBackToGroups)
                    .padding(horizontal = 10.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.Outlined.ChevronLeft, contentDescription = null, tint = MatchaGreen, modifier = Modifier.size(16.dp))
                Text(text = "Ganti Grup", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk)
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CompactCheckbox("Furigana", showFurigana, onShowFuriganaChange)
                CompactCheckbox("Romaji", showRomaji, onShowRomajiChange)
            }
        }

        if (deck.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(24.dp))
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(MatchaTint),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.EmojiEvents, contentDescription = null, tint = MatchaGreen, modifier = Modifier.size(28.dp))
                }
                Text(text = "Grup Ini Selesai!", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                Text(
                    text = "Semua kartu pada grup ini sudah kamu hafalkan. Pilih grup berikutnya!",
                    fontSize = 12.sp,
                    color = WarmGray,
                    textAlign = TextAlign.Center
                )
                Button(
                    onClick = onBackToGroups,
                    colors = ButtonDefaults.buttonColors(containerColor = MatchaGreen, contentColor = CardWhite),
                    shape = CircleShape
                ) {
                    Text("Kembali ke Daftar Grup", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            return
        }

        val card = deck[currentIndex.coerceIn(0, deck.lastIndex)]
        val isMastered = card.id in masteredIds
        val deckPct = (((currentIndex + 1) * 100f) / deck.size).roundToInt()

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MatchaTint)
                        .border(1.dp, MatchaSoftBorder, CircleShape)
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                ) {
                    Text(text = "Grup ${selectedGroup + 1}", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = MatchaGreen)
                }
                Text(
                    text = "$deckPct% (${currentIndex + 1}/${deck.size})",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SumiInk
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(if (isMastered) MatchaTint else HankoTint)
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                Text(
                    text = if (isMastered) "Sudah Hafal" else "Belum Hafal",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isMastered) MatchaGreen else HankoRed
                )
            }
        }

        // 3D Flip Card
        val rotation by animateFloatAsState(
            targetValue = if (flipped) 180f else 0f,
            animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing),
            label = "flashcard_flip"
        )
        val density = LocalDensity.current.density

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clip(RoundedCornerShape(28.dp))
                .clickable(onClick = onFlipCard)
        ) {
            if (rotation <= 90f) {
                // Front side (Washi Ivory Crisp)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .shadow(4.dp, RoundedCornerShape(28.dp))
                        .clip(RoundedCornerShape(28.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(28.dp))
                        .padding(24.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MatchaTint)
                                .border(1.dp, MatchaSoftBorder, CircleShape)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(text = card.level, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = MatchaGreen)
                        }
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(MatchaTint)
                                .clickable { onSpeak(card.kana) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.AutoMirrored.Outlined.VolumeUp, contentDescription = "Dengar", tint = MatchaGreen, modifier = Modifier.size(20.dp))
                        }
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val furiganaText = if (showFurigana && card.kanji.isNotBlank() && card.kanji != card.kana) card.kana else ""
                        Text(
                            text = furiganaText,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MatchaGreen
                        )
                        Text(
                            text = card.kanji.ifBlank { card.kana },
                            fontSize = 44.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SumiInk,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = if (showRomaji) card.romaji else "",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = WarmGray
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.Autorenew, contentDescription = null, tint = WarmGray, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Ketuk kartu untuk melihat arti", fontSize = 11.sp, fontWeight = FontWeight.Medium, color = WarmGray)
                    }
                }
            } else {
                // Back side (Deep Sumi & Matcha Forest)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer { rotationY = 180f }
                        .clip(RoundedCornerShape(28.dp))
                        .background(Brush.linearGradient(listOf(FlashcardBackStart, FlashcardBackMid, FlashcardBackEnd)))
                        .border(1.dp, MatchaGreen.copy(alpha = 0.5f), RoundedCornerShape(28.dp))
                        .padding(24.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(CardWhite.copy(alpha = 0.1f))
                                .border(1.dp, CardWhite.copy(alpha = 0.15f), CircleShape)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "${card.level} • ${card.category}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MatchaSubtleText
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(CardWhite.copy(alpha = 0.1f))
                                .clickable { onSpeak(card.kana) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.AutoMirrored.Outlined.VolumeUp, contentDescription = "Dengar", tint = CardWhite, modifier = Modifier.size(20.dp))
                        }
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${card.kanji.ifBlank { card.kana }} (${card.kana}) • ${card.romaji}",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = GoldReading,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = card.meaning,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = CardWhite,
                            textAlign = TextAlign.Center,
                            lineHeight = 34.sp
                        )
                        HorizontalDivider(color = CardWhite.copy(alpha = 0.12f))
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(CardWhite.copy(alpha = 0.06f))
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "CONTOH KALIMAT",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = GoldReading,
                                letterSpacing = 0.8.sp
                            )
                            Text(
                                text = card.exJp.ifBlank { "—" },
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Medium,
                                color = CardWhite,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            Text(
                                text = card.exId.ifBlank { "Belum ada contoh kalimat." },
                                fontSize = 12.sp,
                                color = CardWhite.copy(alpha = 0.75f),
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    }

                    Text(
                        text = "Ketuk lagi untuk kembali",
                        fontSize = 11.sp,
                        color = CardWhite.copy(alpha = 0.6f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Prev / Shuffle / Next
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                    .clickable(onClick = onPrevCard)
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Outlined.ChevronLeft, contentDescription = null, tint = SumiInk, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Sebelum", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = SumiInk)
            }

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                    .clickable(onClick = onShuffleCards),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Outlined.Shuffle, contentDescription = "Acak Kartu", tint = MatchaGreen, modifier = Modifier.size(18.dp))
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                    .clickable(onClick = onNextCard)
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Lanjut", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = SumiInk)
                Spacer(modifier = Modifier.width(4.dp))
                Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = SumiInk, modifier = Modifier.size(18.dp))
            }
        }

        // Ulangi Lagi / Sudah Hafal
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(HankoTint)
                    .border(1.dp, HankoBorder, RoundedCornerShape(16.dp))
                    .clickable { onMarkStatus(false) }
                    .padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Outlined.Replay, contentDescription = null, tint = HankoRed, modifier = Modifier.size(17.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Ulangi Lagi", fontSize = 13.5.sp, fontWeight = FontWeight.Bold, color = HankoRed)
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MatchaGreen)
                    .clickable { onMarkStatus(true) }
                    .padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = CardWhite, modifier = Modifier.size(17.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Sudah Hafal", fontSize = 13.5.sp, fontWeight = FontWeight.Bold, color = CardWhite)
            }
        }
    }
}

@Composable
private fun CompactCheckbox(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { onCheckedChange(!checked) }
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(checkedColor = MatchaGreen),
            modifier = Modifier.size(28.dp)
        )
        Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = SumiBody)
    }
}
