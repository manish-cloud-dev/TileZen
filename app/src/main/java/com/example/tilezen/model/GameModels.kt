package com.example.tilezen.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class GameTheme(
    val displayName: String,
    val tileSurface: Color,
    val tileEdge: Color,
    val blockedSurface: Color,
    val skyColors: List<Color>
) {
    NATURE(
        displayName = "Nature & Sweets",
        tileSurface = Color(0xFFFFFDF7),
        tileEdge = Color(0xFFD8CBB8),
        blockedSurface = Color(0xFFBDB5A8),
        skyColors = listOf(Color(0xFF1B4332), Color(0xFF2D6A4F), Color(0xFF74C69D), Color(0xFFD8F3DC))
    ),
    NEON(
        displayName = "Neon Cyber",
        tileSurface = Color(0xFF1E1E2E),
        tileEdge = Color(0xFF11111B),
        blockedSurface = Color(0xFF111118),
        skyColors = listOf(Color(0xFF0F0C29), Color(0xFF302B63), Color(0xFF24243E), Color(0xFF1A1A2E))
    ),
    ROYAL(
        displayName = "Royal Sunset",
        tileSurface = Color(0xFFFFF8E7),
        tileEdge = Color(0xFFD4A373),
        blockedSurface = Color(0xFFC2B2A3),
        skyColors = listOf(Color(0xFF3D0C11), Color(0xFF880D1E), Color(0xFFDD2D4A), Color(0xFFF49CBB))
    )
}

enum class TileType(val label: String, val icon: ImageVector, val tint: Color, val neonTint: Color) {
    LEAF("Leaf", Icons.Rounded.Eco, Color(0xFF2E7D32), Color(0xFF00FF87)),
    BERRY("Berry", Icons.Rounded.LocalFlorist, Color(0xFFD81B60), Color(0xFFFF007F)),
    CAKE("Cake", Icons.Rounded.Cake, Color(0xFF8E24AA), Color(0xFFD500F9)),
    STAR("Star", Icons.Rounded.Star, Color(0xFFF57F17), Color(0xFFFFEA00)),
    GEM("Gem", Icons.Rounded.Diamond, Color(0xFF0288D1), Color(0xFF00E5FF)),
    SUN("Sun", Icons.Rounded.WbSunny, Color(0xFFEF6C00), Color(0xFFFF9100)),
    HEART("Heart", Icons.Rounded.Favorite, Color(0xFFE53935), Color(0xFFFF1744)),
    ACORN("Acorn", Icons.Rounded.Park, Color(0xFF5D4037), Color(0xFF64FFDA))
}

data class Tile(
    val id: Int,
    val type: TileType,
    val layer: Int,
    val gridX: Float,
    val gridY: Float,
    val isBlocked: Boolean = false
)

enum class GameStatus { PLAYING, PAUSED, LEVEL_COMPLETE, GAME_OVER }

data class FlyingTileAnim(val tile: Tile, val targetSlotIndex: Int)

data class GameUiState(
    val level: Int = 1,
    val score: Int = 0,
    val highScore: Int = 0,
    val starsEarned: Int = 3,
    val activeTheme: GameTheme = GameTheme.NATURE,
    val isMuted: Boolean = false,
    val boardTiles: List<Tile> = emptyList(),
    val trayTiles: List<Tile> = emptyList(),
    val flyingTile: FlyingTileAnim? = null,
    val undoCount: Int = 3,
    val hintCount: Int = 3,
    val shuffleCount: Int = 3,
    val status: GameStatus = GameStatus.PLAYING
)
