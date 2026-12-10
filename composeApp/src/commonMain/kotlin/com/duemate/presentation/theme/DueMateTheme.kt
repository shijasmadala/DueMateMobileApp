package com.duemate.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = DueMateColors.primary,
    onPrimary = DueMateColors.onPrimary,
    background = DueMateColors.background,
    onBackground = DueMateColors.textPrimary,
    surface = DueMateColors.surface,
    onSurface = DueMateColors.textPrimary,
    outline = DueMateColors.outline,
)

@Composable
fun DueMateTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content,
    )
}
