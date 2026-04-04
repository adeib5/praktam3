package com.example.praktam3.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = BluePrimary,
    onPrimary = OnPrimary,

    secondary = BlueSecondary,

    background = Background,
    onBackground = OnPrimary,

    surface = Surface,
    onSurface = OnSurface,

    secondaryContainer = SecondaryContainer
)

@Composable
fun Praktam3Theme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}