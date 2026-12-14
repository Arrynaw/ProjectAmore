package com.amoreproject.nihongozero.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.ui.theme.MatchaGreen
import com.amoreproject.nihongozero.ui.theme.SumiInk

sealed interface RubySegment {
    data class Plain(val text: String) : RubySegment
    data class Annotated(val base: String, val furigana: String) : RubySegment
}

private val RUBY_REGEX = Regex("""([^\s()（）]+)\(([^()]+)\)""")

fun parseRubySegments(rawText: String): List<RubySegment> {
    val segments = mutableListOf<RubySegment>()
    var cursor = 0
    for (match in RUBY_REGEX.findAll(rawText)) {
        if (match.range.first > cursor) {
            val plain = rawText.substring(cursor, match.range.first)
            plain.forEach { segments.add(RubySegment.Plain(it.toString())) }
        }
        segments.add(RubySegment.Annotated(match.groupValues[1], match.groupValues[2]))
        cursor = match.range.last + 1
    }
    if (cursor < rawText.length) {
        rawText.substring(cursor).forEach { segments.add(RubySegment.Plain(it.toString())) }
    }
    return segments
}

fun stripRubyAnnotations(rawText: String): String {
    return rawText
        .replace(RUBY_REGEX, "$1")
        .replace(Regex("""\[\[([^\]]+)]]"""), "$1")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RubyText(
    rawText: String,
    showFurigana: Boolean,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 19.sp,
    furiganaSize: TextUnit = 10.sp,
    textColor: Color = SumiInk,
    furiganaColor: Color = MatchaGreen,
    fontWeight: FontWeight = FontWeight.Normal
) {
    if (!showFurigana) {
        Text(
            text = stripRubyAnnotations(rawText),
            fontSize = fontSize,
            lineHeight = fontSize * 1.6f,
            color = textColor,
            fontWeight = fontWeight,
            modifier = modifier
        )
        return
    }

    val segments = parseRubySegments(rawText)
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.Start,
        verticalArrangement = Arrangement.Bottom
    ) {
        segments.forEach { seg ->
            when (seg) {
                is RubySegment.Plain -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "", fontSize = furiganaSize, lineHeight = furiganaSize)
                        Text(
                            text = seg.text,
                            fontSize = fontSize,
                            color = textColor,
                            fontWeight = fontWeight
                        )
                    }
                }
                is RubySegment.Annotated -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = seg.furigana,
                            fontSize = furiganaSize,
                            lineHeight = furiganaSize,
                            color = furiganaColor,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = seg.base,
                            fontSize = fontSize,
                            color = textColor,
                            fontWeight = fontWeight
                        )
                    }
                }
            }
        }
    }
}
