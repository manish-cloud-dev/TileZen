package com.example.tilezen.ui.components

import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.tilezen.model.GameTheme
import com.example.tilezen.model.Tile

@Composable
fun CollectionTray(trayTiles: List<Tile>, theme: GameTheme) {
    Row(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFF5D4037))
            .border(2.dp, Color(0xFF8D6E63), RoundedCornerShape(18.dp))
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (slot in 0 until 5) {
            val tile = trayTiles.getOrNull(slot)
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF3E2723)),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.animation.AnimatedVisibility(
                    visible = tile != null,
                    enter = scaleIn(),
                    exit = scaleOut()
                ) {
                    tile?.let {
                        val iconTint = if (theme == GameTheme.NEON) it.type.neonTint else it.type.tint
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(2.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(theme.tileSurface),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = it.type.icon,
                                contentDescription = it.type.label,
                                tint = iconTint,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
