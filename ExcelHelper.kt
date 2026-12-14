package com.amoreproject.nihongozero.data

import com.amoreproject.nihongozero.model.ExcelPreviewResult
import com.amoreproject.nihongozero.model.VocabItem
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/**
 * Pure-Kotlin lightweight OpenXML (.xlsx) reader & writer for Android without heavy Apache POI dependencies.
 */
object ExcelHelper {

    private val EXPORT_HEADERS = listOf(
        "ID", "Level", "Jenis", "Kanji", "Furigana", "Romaji", "Arti", "Contoh_JP", "Contoh_ID"
    )

    fun writeVocabExcel(items: List<VocabItem>, output: OutputStream) {
        val rows = mutableListOf(EXPORT_HEADERS)
        items.forEach { item ->
            rows.add(
                listOf(
                    item.id,
                    item.level,
                    item.category,
                    item.kanji,
                    item.kana,
                    item.romaji,
                    item.meaning,
                    item.exJp,
                    item.exId
                )
            )
        }
        writeRowsAsXlsx(rows, output)
    }

    fun writeTemplateExcel(output: OutputStream) {
        val rows = listOf(
            listOf("Kanji", "Furigana", "Romaji", "Arti", "Level", "Jenis", "Contoh_JP", "Contoh_ID"),
            listOf("猫", "ねこ", "neko", "Kucing", "N5", "Kata Benda", "猫が好きです。", "Saya suka kucing."),
            listOf("走る", "はしる", "hashiru", "Berlari", "N5", "Kata Kerja", "公園を走ります。", "Saya berlari di taman.")
        )
        writeRowsAsXlsx(rows, output)
    }

    fun readVocabExcel(input: InputStream): ExcelPreviewResult {
        return try {
            val entries = mutableMapOf<String, ByteArray>()
            ZipInputStream(input).use { zis ->
                var entry = zis.nextEntry
                while (entry != null) {
                    if (!entry.isDirectory) {
                        entries[entry.name] = zis.readBytes()
                    }
                    entry = zis.nextEntry
                }
            }

            val sharedStrings = entries["xl/sharedStrings.xml"]?.let { parseSharedStrings(it) } ?: emptyList()
            val sheetBytes = entries["xl/worksheets/sheet1.xml"]
                ?: entries.entries.firstOrNull { it.key.startsWith("xl/worksheets/sheet") && it.key.endsWith(".xml") }?.value
                ?: return ExcelPreviewResult(emptyList(), 0, "Sheet tidak ditemukan pada file Excel.")

            val rawRows = parseSheetRows(sheetBytes, sharedStrings)
            if (rawRows.isEmpty()) {
                return ExcelPreviewResult(emptyList(), 0, "File Excel kosong.")
            }

            val headers = rawRows.first().map { it.trim().lowercase() }
            val valid = mutableListOf<VocabItem>()
            var skipped = 0
            val now = System.currentTimeMillis()

            for (rIdx in 1 until rawRows.size) {
                val row = rawRows[rIdx]
                val norm = mutableMapOf<String, String>()
                headers.forEachIndexed { colIdx, key ->
                    if (key.isNotEmpty()) {
                        norm[key] = row.getOrElse(colIdx) { "" }.trim()
                    }
                }

                val kana = norm["furigana"] ?: norm["kana"] ?: norm["hiragana"] ?: ""
                val meaning = norm["arti"] ?: norm["meaning"] ?: norm["terjemahan"] ?: ""
                if (kana.isNotBlank() && meaning.isNotBlank()) {
                    val kanji = (norm["kanji"] ?: "").ifBlank { kana }
                    val romaji = (norm["romaji"] ?: "").ifBlank { kana }
                    val rawLevel = (norm["level"] ?: "N5").uppercase()
                    val level = if (rawLevel == "N4") "N4" else "N5"
                    val category = (norm["jenis"] ?: norm["category"] ?: "").ifBlank { "Kata Benda" }
                    val exJp = norm["contoh_jp"] ?: norm["contoh"] ?: ""
                    val exId = norm["contoh_id"] ?: ""
                    val rowId = (norm["id"] ?: "").ifBlank { "xlsx_${now}_${rIdx - 1}" }

                    valid.add(
                        VocabItem(
                            id = rowId,
                            level = level,
                            category = category,
                            kanji = kanji,
                            kana = kana,
                            romaji = romaji,
                            meaning = meaning,
                            exJp = exJp,
                            exId = exId
                        )
                    )
                } else if (row.any { it.isNotBlank() }) {
                    skipped++
                }
            }

            if (valid.isEmpty()) {
                ExcelPreviewResult(
                    emptyList(),
                    skipped,
                    "Tidak ditemukan baris valid. Pastikan terdapat kolom Furigana dan Arti."
                )
            } else {
                ExcelPreviewResult(valid, skipped, null)
            }
        } catch (e: Exception) {
            ExcelPreviewResult(
                emptyList(),
                0,
                "Gagal membaca file Excel. Pastikan format file benar (.xlsx)."
            )
        }
    }

    private fun parseSharedStrings(bytes: ByteArray): List<String> {
        val list = mutableListOf<String>()
        val factory = XmlPullParserFactory.newInstance()
        val parser = factory.newPullParser()
        parser.setInput(ByteArrayInputStream(bytes), "UTF-8")

        var inSi = false
        var inT = false
        val current = StringBuilder()

        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            when (event) {
                XmlPullParser.START_TAG -> when (parser.name) {
                    "si" -> {
                        inSi = true
                        current.clear()
                    }
                    "t" -> if (inSi) inT = true
                }
                XmlPullParser.TEXT -> if (inSi && inT) current.append(parser.text ?: "")
                XmlPullParser.END_TAG -> when (parser.name) {
                    "t" -> inT = false
                    "si" -> {
                        list.add(current.toString())
                        inSi = false
                    }
                }
            }
            event = parser.next()
        }
        return list
    }

    private fun parseSheetRows(bytes: ByteArray, sharedStrings: List<String>): List<List<String>> {
        val rows = mutableListOf<List<String>>()
        val factory = XmlPullParserFactory.newInstance()
        val parser = factory.newPullParser()
        parser.setInput(ByteArrayInputStream(bytes), "UTF-8")

        var currentRow = mutableListOf<String>()
        var currentCellType = ""
        var currentColIndex = -1
        var inValue = false
        var inInlineT = false
        val textBuf = StringBuilder()

        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            when (event) {
                XmlPullParser.START_TAG -> when (parser.name) {
                    "row" -> currentRow = mutableListOf()
                    "c" -> {
                        val ref = parser.getAttributeValue(null, "r") ?: ""
                        currentColIndex = columnIndexFromRef(ref)
                        currentCellType = parser.getAttributeValue(null, "t") ?: ""
                        textBuf.clear()
                    }
                    "v" -> {
                        inValue = true
                        textBuf.clear()
                    }
                    "t" -> if (currentCellType == "inlineStr") {
                        inInlineT = true
                    }
                }
                XmlPullParser.TEXT -> {
                    if (inValue || inInlineT) textBuf.append(parser.text ?: "")
                }
                XmlPullParser.END_TAG -> when (parser.name) {
                    "v" -> inValue = false
                    "t" -> inInlineT = false
                    "c" -> {
                        val raw = textBuf.toString()
                        val value = when (currentCellType) {
                            "s" -> raw.toIntOrNull()?.let { sharedStrings.getOrNull(it) } ?: ""
                            else -> raw
                        }
                        if (currentColIndex >= 0) {
                            while (currentRow.size <= currentColIndex) currentRow.add("")
                            currentRow[currentColIndex] = value
                        } else {
                            currentRow.add(value)
                        }
                    }
                    "row" -> rows.add(currentRow)
                }
            }
            event = parser.next()
        }
        return rows
    }

    private fun columnIndexFromRef(ref: String): Int {
        val letters = ref.takeWhile { it.isLetter() }.uppercase()
        if (letters.isEmpty()) return -1
        var index = 0
        for (ch in letters) {
            index = index * 26 + (ch - 'A' + 1)
        }
        return index - 1
    }

    private fun writeRowsAsXlsx(rows: List<List<String>>, output: OutputStream) {
        val sheetXml = buildString {
            append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
            append("""<worksheet xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main">""")
            append("<sheetData>")
            rows.forEachIndexed { rIdx, cols ->
                val rowNum = rIdx + 1
                append("""<row r="$rowNum">""")
                cols.forEachIndexed { cIdx, value ->
                    val cellRef = "${columnName(cIdx)}$rowNum"
                    append("""<c r="$cellRef" t="inlineStr"><is><t>${escapeXml(value)}</t></is></c>""")
                }
                append("</row>")
            }
            append("</sheetData></worksheet>")
        }

        val contentTypes = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
  <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
  <Default Extension="xml" ContentType="application/xml"/>
  <Override PartName="/xl/workbook.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml"/>
  <Override PartName="/xl/worksheets/sheet1.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/>
</Types>"""

        val rootRels = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="xl/workbook.xml"/>
</Relationships>"""

        val workbookXml = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<workbook xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships">
  <sheets>
    <sheet name="Kosakata" sheetId="1" r:id="rId1"/>
  </sheets>
</workbook>"""

        val workbookRels = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet" Target="worksheets/sheet1.xml"/>
</Relationships>"""

        ZipOutputStream(output).use { zos ->
            fun addEntry(name: String, content: String) {
                zos.putNextEntry(ZipEntry(name))
                zos.write(content.toByteArray(Charsets.UTF_8))
                zos.closeEntry()
            }
            addEntry("[Content_Types].xml", contentTypes)
            addEntry("_rels/.rels", rootRels)
            addEntry("xl/workbook.xml", workbookXml)
            addEntry("xl/_rels/workbook.xml.rels", workbookRels)
            addEntry("xl/worksheets/sheet1.xml", sheetXml)
        }
    }

    private fun columnName(index: Int): String {
        var i = index
        val sb = StringBuilder()
        while (i >= 0) {
            sb.append(('A' + (i % 26)))
            i = (i / 26) - 1
        }
        return sb.reverse().toString()
    }

    private fun escapeXml(value: String): String {
        return value
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;")
    }
}
