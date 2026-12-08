package com.example.tilezen.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF2D6A4F),
    secondary = Color(0xFF52B788),
    tertiary = Color(0xFFD8F3DC),
    surface = Color(0xFFFFFDF7),
    onSurface = Color(0xFF1B4332)
)

@Composable
fun TileZenTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
