package com.example.tilezen.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import com.example.tilezen.model.GameTheme
import com.example.tilezen.model.Tile

@Composable
fun TileBoard(
    tiles: List<Tile>,
    theme: GameTheme,
    onTileClick: (Tile) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current

    BoxWithConstraints(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        val tileSize = minOf(maxWidth / 5f, maxHeight / 6f).coerceAtMost(64.dp)
        Box(modifier = Modifier.size(tileSize * 5f, tileSize * 6f)) {
            tiles.sortedWith(compareBy({ it.layer }, { it.gridY }, { it.gridX })).forEach { tile ->
                val scale by animateFloatAsState(if (tile.isBlocked) 0.98f else 1f, label = "scale")
                val iconTint = if (theme == GameTheme.NEON) tile.type.neonTint else tile.type.tint

                Box(
                    modifier = Modifier
                        .offset(x = tileSize * tile.gridX, y = tileSize * tile.gridY - (tile.layer * 2).dp)
                        .size(tileSize * scale)
                        .padding(2.dp)
                        .shadow((4 + tile.layer * 2).dp, RoundedCornerShape(12.dp))
                        .clip(RoundedCornerShape(12.dp))
                        .background(theme.tileEdge)
                        .clickable(enabled = !tile.isBlocked) {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onTileClick(tile)
                        }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 5.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (tile.isBlocked) theme.blockedSurface else theme.tileSurface)
                            .border(1.dp, theme.tileEdge.copy(alpha = 0.6f), RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = tile.type.icon,
                            contentDescription = tile.type.label,
                            tint = if (tile.isBlocked) iconTint.copy(alpha = 0.35f) else iconTint,
                            modifier = Modifier.size(tileSize * 0.54f)
                        )
                    }
                }
            }
        }
    }
}
