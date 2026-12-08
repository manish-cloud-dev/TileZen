package com.example.tilezen.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Undo
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BoosterBar(
    undoCount: Int,
    hintCount: Int,
    shuffleCount: Int,
    onUndo: () -> Unit,
    onHint: () -> Unit,
    onShuffle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        BoosterButton(Icons.Rounded.Undo, "Undo", undoCount, onUndo)
        BoosterButton(Icons.Rounded.Lightbulb, "Hint", hintCount, onHint)
        BoosterButton(Icons.Rounded.Shuffle, "Shuffle", shuffleCount, onShuffle)
    }
}

@Composable
private fun BoosterButton(
    icon: ImageVector,
    label: String,
    count: Int,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        BadgedBox(
            badge = {
                Badge(containerColor = Color(0xFFF57F17)) {
                    Text("$count", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        ) {
            FilledIconButton(
                onClick = onClick,
                enabled = count > 0,
                modifier = Modifier.size(54.dp),
                shape = CircleShape,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Color(0xFFFFFDF7),
                    contentColor = Color(0xFF1B4332)
                )
            ) {
                Icon(icon, contentDescription = label, modifier = Modifier.size(26.dp))
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = label,
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .background(Color.Black.copy(alpha = 0.25f), CircleShape)
                .padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}
