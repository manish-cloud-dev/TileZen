package com.example.tilezen.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.tilezen.model.FlyingTileAnim
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun FlyingTileOverlay(
    flyingTile: FlyingTileAnim?,
    boardOrigin: Offset,
    boardTileSizePx: Float,
    trayOrigin: Offset,
    traySlotWidthPx: Float
) {
    if (flyingTile == null || boardTileSizePx <= 0f) return

    val progress = remember(flyingTile.tile.id) { Animatable(0f) }
    LaunchedEffect(flyingTile.tile.id) {
        progress.animateTo(1f, animationSpec = tween(210, easing = FastOutSlowInEasing))
    }

    val t = progress.value
    val startX = boardOrigin.x + flyingTile.tile.gridX * boardTileSizePx
    val startY = boardOrigin.y + flyingTile.tile.gridY * boardTileSizePx
    val endX = trayOrigin.x + flyingTile.targetSlotIndex * traySlotWidthPx
    val endY = trayOrigin.y

    val arcLift = sin(t * Math.PI).toFloat() * 48f
    val currentX = startX + (endX - startX) * t
    val currentY = startY + (endY - startY) * t - arcLift
    val sizeDp = with(LocalDensity.current) { boardTileSizePx.toDp() }

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .offset { IntOffset(currentX.roundToInt(), currentY.roundToInt()) }
                .size(sizeDp)
                .padding(2.dp)
                .shadow(10.dp, RoundedCornerShape(12.dp))
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFFFFDF7))
                .border(1.5.dp, Color(0xFF52B788), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = flyingTile.tile.type.icon,
                contentDescription = flyingTile.tile.type.label,
                tint = flyingTile.tile.type.tint,
                modifier = Modifier.size(sizeDp * 0.56f)
            )
        }
    }
}
