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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import com.example.tilezen.model.Tile

@Composable
fun TileBoard(
    tiles: List<Tile>,
    onTileClick: (Tile) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current

    BoxWithConstraints(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        val cols = 5f
        val rows = 6f
        val tileSize = minOf(maxWidth / cols, maxHeight / rows).coerceAtMost(64.dp)
        val boardWidth = tileSize * cols
        val boardHeight = tileSize * rows

        Box(modifier = Modifier.size(boardWidth, boardHeight)) {
            tiles.sortedWith(compareBy({ it.layer }, { it.gridY }, { it.gridX })).forEach { tile ->
                val elevationOffset = (tile.layer * 2).dp
                val scale by animateFloatAsState(if (tile.isBlocked) 0.98f else 1f, label = "scale")

                Box(
                    modifier = Modifier
                        .offset(
                            x = tileSize * tile.gridX,
                            y = tileSize * tile.gridY - elevationOffset
                        )
                        .size(tileSize * scale)
                        .padding(2.dp)
                        .shadow(elevation = (4 + tile.layer * 2).dp, shape = RoundedCornerShape(12.dp))
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFD8CBB8))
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
                            .background(if (tile.isBlocked) Color(0xFFBDB5A8) else Color(0xFFFFFDF7))
                            .border(1.dp, Color(0xFFE6DCCB), RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = tile.type.icon,
                            contentDescription = tile.type.label,
                            tint = if (tile.isBlocked) tile.type.tint.copy(alpha = 0.35f) else tile.type.tint,
                            modifier = Modifier.size(tileSize * 0.54f)
                        )
                    }
                }
            }
        }
    }
}
