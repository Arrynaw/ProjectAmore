package com.amoreproject.nihongozero.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CloudUpload
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.model.ExcelPreviewResult
import com.amoreproject.nihongozero.model.VocabItem
import com.amoreproject.nihongozero.ui.theme.CardWhite
import com.amoreproject.nihongozero.ui.theme.HankoBorder
import com.amoreproject.nihongozero.ui.theme.HankoRed
import com.amoreproject.nihongozero.ui.theme.HankoTint
import com.amoreproject.nihongozero.ui.theme.MatchaAccentBorder
import com.amoreproject.nihongozero.ui.theme.MatchaGreen
import com.amoreproject.nihongozero.ui.theme.MatchaTint
import com.amoreproject.nihongozero.ui.theme.SumiInk
import com.amoreproject.nihongozero.ui.theme.WarmGray
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.ui.theme.WashiSep

@Composable
fun VocabScreen(
    vocabList: List<VocabItem>,
    masteredIds: Set<String>,
    search: String,
    levelFilter: String,
    categoryFilter: String,
    statusFilter: String,
    onSearchChange: (String) -> Unit,
    onLevelFilterChange: (String) -> Unit,
    onCategoryFilterChange: (String) -> Unit,
    onStatusFilterChange: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onToggleMastered: (String) -> Unit,
    onDeleteCustom: (String) -> Unit,
    isCustomOrImported: (String) -> Boolean,
    onOpenAddVocab: () -> Unit
) {
    val q = search.trim().lowercase()
    val filtered = remember(vocabList, masteredIds, q, levelFilter, categoryFilter, statusFilter) {
        vocabList.filter { item ->
            if (levelFilter != "ALL" && item.level != levelFilter) return@filter false
            if (categoryFilter != "ALL" && item.category != categoryFilter) return@filter false
            val isMastered = item.id in masteredIds
            if (statusFilter == "MASTERED" && !isMastered) return@filter false
            if (statusFilter == "UNMASTERED" && isMastered) return@filter false
            if (q.isNotEmpty()) {
                val hay = "${item.kanji} ${item.kana} ${item.romaji} ${item.meaning}".lowercase()
                if (!hay.contains(q)) return@filter false
            }
            true
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            WashiSearchBar(
                value = search,
                onValueChange = onSearchChange,
                placeholder = "Cari kanji, kana, romaji, atau arti..."
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterDropdownChip(
                    modifier = Modifier.weight(1f),
                    selectedValue = levelFilter,
                    options = listOf("ALL" to "Level: Semua", "N5" to "JLPT N5", "N4" to "JLPT N4"),
                    onSelect = onLevelFilterChange
                )
                FilterDropdownChip(
                    modifier = Modifier.weight(1f),
                    selectedValue = categoryFilter,
                    options = listOf(
                        "ALL" to "Jenis: Semua",
                        "Kata Benda" to "Kata Benda",
                        "Kata Kerja" to "Kata Kerja",
                        "Kata Sifat" to "Kata Sifat",
                        "Ungkapan" to "Ungkapan"
                    ),
                    onSelect = onCategoryFilterChange
                )
                FilterDropdownChip(
                    modifier = Modifier.weight(1f),
                    selectedValue = statusFilter,
                    options = listOf(
                        "ALL" to "Status: Semua",
                        "UNMASTERED" to "Belum Hafal",
                        "MASTERED" to "Sudah Hafal"
                    ),
                    onSelect = onStatusFilterChange
                )
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${filtered.size} kosakata",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = WarmGray
                )
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = onOpenAddVocab)
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "＋", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                    Text(text = "Tambah Baru", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                }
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
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Tidak ada kosakata ditemukan",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SumiInk
                    )
                    Text(
                        text = "Coba ubah kata kunci pencarian atau filter di atas.",
                        fontSize = 12.sp,
                        color = WarmGray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            items(filtered, key = { it.id }) { item ->
                val isMastered = item.id in masteredIds
                val canDelete = isCustomOrImported(item.id)
                VocabCard(
                    item = item,
                    isMastered = isMastered,
                    canDelete = canDelete,
                    onSpeak = { onSpeak(item.kana) },
                    onToggleMastered = { onToggleMastered(item.id) },
                    onDelete = { onDeleteCustom(item.id) }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun VocabCard(
    item: VocabItem,
    isMastered: Boolean,
    canDelete: Boolean,
    onSpeak: () -> Unit,
    onToggleMastered: () -> Unit,
    onDelete: () -> Unit
) {
    val borderColor = if (isMastered) MatchaAccentBorder else WashiSep
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(CardWhite)
            .border(1.dp, borderColor, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (item.level == "N5") MatchaTint else HankoTint)
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = item.level,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (item.level == "N5") MatchaGreen else HankoRed
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(WashiBg)
                            .border(1.dp, WashiSep, CircleShape)
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = item.category,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = WarmGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = item.kanji.ifBlank { item.kana },
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SumiInk
                    )
                    if (item.kanji.isNotBlank() && item.kanji != item.kana) {
                        Text(
                            text = "(${item.kana})",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MatchaGreen,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                    }
                    Text(
                        text = item.romaji,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = WarmGray,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                }

                Text(
                    text = item.meaning,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = SumiInk,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(MatchaTint)
                        .clickable(onClick = onSpeak),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.VolumeUp,
                        contentDescription = "Dengar Pelafalan",
                        tint = MatchaGreen,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(if (isMastered) MatchaGreen else WashiBg)
                        .border(1.dp, if (isMastered) MatchaGreen else WashiSep, CircleShape)
                        .clickable(onClick = onToggleMastered),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Check,
                        contentDescription = "Tandai Hafal",
                        tint = if (isMastered) CardWhite else WarmGray,
                        modifier = Modifier.size(16.dp)
                    )
                }

                if (canDelete) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(HankoTint)
                            .clickable(onClick = onDelete),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.DeleteOutline,
                            contentDescription = "Hapus",
                            tint = HankoRed,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
            }
        }

        if (item.exJp.isNotBlank()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(WashiBg)
                    .border(1.dp, WashiSep.copy(alpha = 0.7f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Text(
                    text = item.exJp,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SumiInk
                )
                if (item.exId.isNotBlank()) {
                    Text(
                        text = item.exId,
                        fontSize = 11.5.sp,
                        color = WarmGray,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun WashiSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(CardWhite)
            .border(1.dp, WashiSep, RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Outlined.Search,
            contentDescription = null,
            tint = WarmGray,
            modifier = Modifier.size(18.dp)
        )
        Box(modifier = Modifier.weight(1f)) {
            if (value.isEmpty()) {
                Text(text = placeholder, fontSize = 14.sp, color = WarmGray, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(fontSize = 14.sp, color = SumiInk),
                cursorBrush = SolidColor(MatchaGreen),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun FilterDropdownChip(
    selectedValue: String,
    options: List<Pair<String, String>>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val currentLabel = options.firstOrNull { it.first == selectedValue }?.second ?: selectedValue

    Box(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(CardWhite)
                .border(1.dp, WashiSep, RoundedCornerShape(12.dp))
                .clickable { expanded = true }
                .padding(horizontal = 10.dp, vertical = 9.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = currentLabel,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = SumiInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = Icons.Outlined.KeyboardArrowDown,
                contentDescription = null,
                tint = WarmGray,
                modifier = Modifier.size(15.dp)
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = CardWhite
        ) {
            options.forEach { (value, label) ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = label,
                            fontSize = 13.sp,
                            fontWeight = if (value == selectedValue) FontWeight.Bold else FontWeight.Normal,
                            color = if (value == selectedValue) MatchaGreen else SumiInk
                        )
                    },
                    onClick = {
                        expanded = false
                        onSelect(value)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddVocabBottomSheet(
    onDismiss: () -> Unit,
    onSave: (
        kanji: String,
        kana: String,
        romaji: String,
        meaning: String,
        level: String,
        category: String,
        exJp: String,
        exId: String
    ) -> Unit
) {
    var kanji by remember { mutableStateOf("") }
    var kana by remember { mutableStateOf("") }
    var romaji by remember { mutableStateOf("") }
    var meaning by remember { mutableStateOf("") }
    var level by remember { mutableStateOf("N5") }
    var category by remember { mutableStateOf("Kata Benda") }
    var exJp by remember { mutableStateOf("") }
    var exId by remember { mutableStateOf("") }

    val canSave = kana.isNotBlank() && romaji.isNotBlank() && meaning.isNotBlank()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = WashiBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Batal",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MatchaGreen,
                    modifier = Modifier.clickable(onClick = onDismiss)
                )
                Text(
                    text = "Kosakata Baru",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = SumiInk
                )
                Text(
                    text = "Simpan",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (canSave) MatchaGreen else WarmGray.copy(alpha = 0.45f),
                    modifier = Modifier.clickable(enabled = canSave) {
                        onSave(kanji, kana, romaji, meaning, level, category, exJp, exId)
                    }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
            ) {
                SheetInlineField("Kanji", kanji, { kanji = it }, "Opsional (mis. 猫)")
                HorizontalDivider(color = WashiSep)
                SheetInlineField("Kana *", kana, { kana = it }, "Wajib (mis. ねこ)")
                HorizontalDivider(color = WashiSep)
                SheetInlineField("Romaji *", romaji, { romaji = it }, "neko")
                HorizontalDivider(color = WashiSep)
                SheetInlineField("Arti *", meaning, { meaning = it }, "Kucing")
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
            ) {
                SheetSelectRow(
                    label = "Level JLPT",
                    selected = level,
                    options = listOf("N5" to "JLPT N5", "N4" to "JLPT N4"),
                    onSelect = { level = it }
                )
                HorizontalDivider(color = WashiSep)
                SheetSelectRow(
                    label = "Jenis Kata",
                    selected = category,
                    options = listOf(
                        "Kata Benda" to "Kata Benda",
                        "Kata Kerja" to "Kata Kerja",
                        "Kata Sifat" to "Kata Sifat",
                        "Ungkapan" to "Ungkapan"
                    ),
                    onSelect = { category = it }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardWhite)
                    .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
            ) {
                SheetFullWidthField(exJp, { exJp = it }, "Contoh kalimat Jepang (opsional)")
                HorizontalDivider(color = WashiSep)
                SheetFullWidthField(exId, { exId = it }, "Arti contoh kalimat (opsional)")
            }

            Button(
                onClick = { onSave(kanji, kana, romaji, meaning, level, category, exJp, exId) },
                enabled = canSave,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MatchaGreen,
                    contentColor = CardWhite,
                    disabledContainerColor = MatchaGreen.copy(alpha = 0.4f)
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(text = "Simpan ke Daftar Kosakata", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun SheetInlineField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = WarmGray,
            modifier = Modifier.width(86.dp)
        )
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
            if (value.isEmpty()) {
                Text(text = placeholder, fontSize = 14.sp, color = WarmGray.copy(alpha = 0.65f))
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(fontSize = 14.sp, color = SumiInk, textAlign = TextAlign.End),
                cursorBrush = SolidColor(MatchaGreen),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun SheetFullWidthField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        if (value.isEmpty()) {
            Text(text = placeholder, fontSize = 14.sp, color = WarmGray.copy(alpha = 0.65f))
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = TextStyle(fontSize = 14.sp, color = SumiInk),
            cursorBrush = SolidColor(MatchaGreen),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun SheetSelectRow(
    label: String,
    selected: String,
    options: List<Pair<String, String>>,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedLabel = options.firstOrNull { it.first == selected }?.second ?: selected
    Box {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = WarmGray)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(text = selectedLabel, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MatchaGreen)
                Icon(Icons.Outlined.KeyboardArrowDown, contentDescription = null, tint = MatchaGreen, modifier = Modifier.size(16.dp))
            }
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }, containerColor = CardWhite) {
            options.forEach { (v, l) ->
                DropdownMenuItem(
                    text = { Text(l, fontWeight = if (v == selected) FontWeight.Bold else FontWeight.Normal) },
                    onClick = {
                        expanded = false
                        onSelect(v)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ImportExcelBottomSheet(
    preview: ExcelPreviewResult?,
    selectedFilename: String,
    skipDuplicates: Boolean,
    onDismiss: () -> Unit,
    onDownloadTemplate: () -> Unit,
    onPickExcelFile: () -> Unit,
    onSkipDuplicatesChange: (Boolean) -> Unit,
    onConfirmImport: () -> Unit
) {
    val validRows = preview?.validRows.orEmpty()
    val errorMsg = preview?.error

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = WashiBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 22.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Tutup",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MatchaGreen,
                    modifier = Modifier.clickable(onClick = onDismiss)
                )
                Text(
                    text = "Import Excel (.xlsx)",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = SumiInk
                )
                Row(
                    modifier = Modifier.clickable(onClick = onDownloadTemplate),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(Icons.Outlined.Download, contentDescription = null, tint = HankoRed, modifier = Modifier.size(15.dp))
                    Text(text = "Template", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = HankoRed)
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f, fill = false)
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Pastikan file .xlsx memiliki kolom Furigana & Arti. Jika mengedit hasil Export, jangan ubah kolom ID agar baris lama diperbarui, bukan dibuat duplikat. Unduh template untuk format awal.",
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        color = WarmGray
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(
                            "Kanji" to false,
                            "Furigana*" to true,
                            "Romaji" to false,
                            "Arti*" to true,
                            "Level" to false,
                            "Jenis" to false
                        ).forEach { (col, required) ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (required) MatchaTint else WashiBg)
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = col,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = if (required) FontWeight.Bold else FontWeight.Normal,
                                    color = if (required) MatchaGreen else WarmGray
                                )
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(CardWhite)
                        .border(2.dp, MatchaAccentBorder, RoundedCornerShape(20.dp))
                        .clickable(onClick = onPickExcelFile)
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MatchaTint),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.CloudUpload, contentDescription = null, tint = MatchaGreen, modifier = Modifier.size(22.dp))
                    }
                    Text(text = "Pilih File Excel (.xlsx)", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumiInk)
                    Text(text = "Ketuk untuk membuka pengelola file", fontSize = 12.sp, color = WarmGray)
                    if (selectedFilename.isNotBlank()) {
                        Box(
                            modifier = Modifier
                                .padding(top = 4.dp)
                                .clip(CircleShape)
                                .background(MatchaTint)
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(text = selectedFilename, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = MatchaGreen)
                        }
                    }
                }

                if (!errorMsg.isNullOrBlank()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(HankoTint)
                            .border(1.dp, HankoBorder, RoundedCornerShape(14.dp))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Outlined.ErrorOutline, contentDescription = null, tint = HankoRed, modifier = Modifier.size(16.dp))
                        Text(text = errorMsg, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = HankoRed)
                    }
                }

                if (validRows.isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(CardWhite)
                            .border(1.dp, WashiSep, RoundedCornerShape(14.dp))
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "${validRows.size} baris siap masuk",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MatchaGreen
                            )
                            val skipped = preview?.skippedCount ?: 0
                            if (skipped > 0) {
                                Text(
                                    text = "($skipped dilewati)",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = HankoRed
                                )
                            }
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable { onSkipDuplicatesChange(!skipDuplicates) }
                        ) {
                            Checkbox(
                                checked = skipDuplicates,
                                onCheckedChange = onSkipDuplicatesChange,
                                colors = CheckboxDefaults.colors(checkedColor = MatchaGreen)
                            )
                            Text(text = "Skip duplikat", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = WarmGray)
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(CardWhite)
                            .border(1.dp, WashiSep, RoundedCornerShape(16.dp))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(WashiBg)
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text("Kanji", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = WarmGray, modifier = Modifier.weight(1f))
                            Text("Kana", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = WarmGray, modifier = Modifier.weight(1f))
                            Text("Arti", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = WarmGray, modifier = Modifier.weight(1.3f))
                            Text("Lvl", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = WarmGray, modifier = Modifier.width(34.dp))
                        }
                        validRows.take(15).forEach { row ->
                            HorizontalDivider(color = WashiSep)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(row.kanji, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(row.kana, fontSize = 12.sp, color = MatchaGreen, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(row.meaning, fontSize = 12.sp, color = SumiInk, modifier = Modifier.weight(1.3f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(row.level, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SumiInk, modifier = Modifier.width(34.dp))
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onConfirmImport,
                enabled = validRows.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MatchaGreen,
                    contentColor = CardWhite,
                    disabledContainerColor = MatchaGreen.copy(alpha = 0.4f)
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Icon(Icons.Outlined.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Import Kosakata Sekarang", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
