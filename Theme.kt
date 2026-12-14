package com.amoreproject.nihongozero.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val NihongoZeroLightColorScheme = lightColorScheme(
    primary = MatchaGreen,
    onPrimary = CardWhite,
    primaryContainer = MatchaTint,
    onPrimaryContainer = MatchaGreen,
    secondary = HankoRed,
    onSecondary = CardWhite,
    secondaryContainer = HankoTint,
    onSecondaryContainer = HankoRed,
    background = WashiBg,
    onBackground = SumiInk,
    surface = CardWhite,
    onSurface = SumiInk,
    surfaceVariant = SandSurface,
    onSurfaceVariant = WarmGray,
    outline = WashiSep
)

@Composable
fun NihongoZeroTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NihongoZeroLightColorScheme,
        typography = AppTypography,
        content = content
    )
}
