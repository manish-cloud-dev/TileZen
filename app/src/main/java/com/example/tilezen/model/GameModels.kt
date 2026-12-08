package com.example.tilezen.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class TileType(val label: String, val icon: ImageVector, val tint: Color) {
    LEAF("Leaf", Icons.Rounded.Eco, Color(0xFF2E7D32)),
    BERRY("Berry", Icons.Rounded.LocalFlorist, Color(0xFFD81B60)),
    CAKE("Cake", Icons.Rounded.Cake, Color(0xFF8E24AA)),
    STAR("Star", Icons.Rounded.Star, Color(0xFFF57F17)),
    GEM("Gem", Icons.Rounded.Diamond, Color(0xFF0288D1)),
    SUN("Sun", Icons.Rounded.WbSunny, Color(0xFFEF6C00)),
    HEART("Heart", Icons.Rounded.Favorite, Color(0xFFE53935)),
    ACORN("Acorn", Icons.Rounded.Park, Color(0xFF5D4037))
}

data class Tile(
    val id: Int,
    val type: TileType,
    val layer: Int,
    val gridX: Float, // 0f..5f (each tile occupies 1.0 x 1.0 grid units)
    val gridY: Float, // 0f..6f
    val isBlocked: Boolean = false
)

enum class GameStatus { PLAYING, PAUSED, LEVEL_COMPLETE, GAME_OVER }

data class FlyingTileAnim(
    val tile: Tile,
    val targetSlotIndex: Int
)

data class GameUiState(
    val level: Int = 1,
    val score: Int = 0,
    val highScore: Int = 0,
    val isMuted: Boolean = false,
    val boardTiles: List<Tile> = emptyList(),
    val trayTiles: List<Tile> = emptyList(),
    val flyingTile: FlyingTileAnim? = null,
    val undoCount: Int = 3,
    val hintCount: Int = 3,
    val shuffleCount: Int = 3,
    val status: GameStatus = GameStatus.PLAYING
)


