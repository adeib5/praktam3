package com.example.praktam3.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PurplePrimary,
    secondary = PurpleSecondary,
    tertiary = PurpleTertiary,
    background = GrayBackground,
    surface = GraySurface,
    onPrimary = OnPurple,
    onSecondary = OnPurple,
    onTertiary = OnPurple,
    onBackground = WhiteText,
    onSurface = WhiteText,
    secondaryContainer = GrayCard
)

@Composable
fun Praktam3Theme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
