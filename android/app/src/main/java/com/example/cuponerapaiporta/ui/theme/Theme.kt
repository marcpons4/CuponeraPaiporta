package com.example.cuponerapaiporta.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(
    primary = Turquoise,
    onPrimary = Black,
    primaryContainer = TurquoiseLight,
    onPrimaryContainer = Black,

    secondary = Blue,
    onSecondary = White,

    tertiary = Yellow,
    onTertiary = Black,

    background = Background,
    onBackground = Black,

    surface = Surface,
    onSurface = Black,

    outline = LightGray,
    error = Error
)

@Composable
fun CuponeraPaiportaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = AppTypography,
        content = content
    )
}