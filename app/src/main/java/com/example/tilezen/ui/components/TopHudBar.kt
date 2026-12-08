package com.example.tilezen.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Stars
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TopHudBar(
    level: Int,
    score: Int,
    onConfigClick: () -> Unit,
    onQuitClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFFFFFDF7).copy(alpha = 0.92f)
        ) {
            Text(
                text = "Level $level",
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B4332)
            )
        }

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFFFFFDF7).copy(alpha = 0.92f)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(Icons.Rounded.Stars, contentDescription = null, tint = Color(0xFFF57F17))
                Text(
                    text = "$score",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B4332)
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onConfigClick,
                modifier = Modifier
                    .size(42.dp)
                    .background(Color(0xFFFFFDF7).copy(alpha = 0.92f), CircleShape)
            ) {
                Icon(Icons.Rounded.Settings, contentDescription = "Config", tint = Color(0xFF1B4332))
            }

            IconButton(
                onClick = onQuitClick,
                modifier = Modifier
                    .size(42.dp)
                    .background(Color(0xFFFFFDF7).copy(alpha = 0.92f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ExitToApp,
                    contentDescription = "Quit",
                    tint = Color(0xFFC62828)
                )
            }
        }
    }
}
