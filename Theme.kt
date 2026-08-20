package com.ahmad.wordquest.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val WordQuestColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = DeepSpace,
    secondary = NeonMagenta,
    onSecondary = DeepSpace,
    tertiary = NeonPurple,
    background = DeepSpace,
    onBackground = TextPrimary,
    surface = CardSurface,
    onSurface = TextPrimary,
    surfaceVariant = CardSurfaceLight,
    error = NeonRed
)

@Composable
fun WordQuestTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WordQuestColorScheme,
        content = content
    )
}
