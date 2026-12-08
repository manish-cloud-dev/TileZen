package com.example.tilezen.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tilezen.model.GameStatus

@Composable
fun GameStatusDialog(
    status: GameStatus,
    level: Int,
    score: Int,
    highScore: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onResume: () -> Unit,
    onRestart: () -> Unit,
    onNextLevel: () -> Unit,
    onQuit: () -> Unit
) {
    if (status == GameStatus.PLAYING) return

    val title = when (status) {
        GameStatus.PAUSED -> "Game Paused"
        GameStatus.LEVEL_COMPLETE -> "Level $level Complete!"
        GameStatus.GAME_OVER -> "Out of Space!"
        else -> ""
    }

    AlertDialog(
        onDismissRequest = { if (status == GameStatus.PAUSED) onResume() },
        title = { Text(title, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Score: $score  •  Best: $highScore")
                Spacer(Modifier.height(4.dp))
                when (status) {
                    GameStatus.PAUSED -> {
                        Button(onClick = onResume, modifier = Modifier.fillMaxWidth()) { Text("Resume") }
                        OutlinedButton(onClick = onToggleMute, modifier = Modifier.fillMaxWidth()) {
                            Icon(
                                imageVector = if (isMuted) Icons.Rounded.VolumeOff else Icons.Rounded.VolumeUp,
                                contentDescription = null
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(if (isMuted) "Sound: Off" else "Sound: On")
                        }
                        OutlinedButton(onClick = onRestart, modifier = Modifier.fillMaxWidth()) { Text("Restart Level") }
                        TextButton(onClick = onQuit, modifier = Modifier.fillMaxWidth()) { Text("Quit Game") }
                    }
                    GameStatus.LEVEL_COMPLETE -> {
                        Button(onClick = onNextLevel, modifier = Modifier.fillMaxWidth()) { Text("Next Level") }
                        OutlinedButton(onClick = onRestart, modifier = Modifier.fillMaxWidth()) { Text("Replay Level") }
                    }
                    GameStatus.GAME_OVER -> {
                        Button(onClick = onRestart, modifier = Modifier.fillMaxWidth()) { Text("Restart Level") }
                        TextButton(onClick = onQuit, modifier = Modifier.fillMaxWidth()) { Text("Quit Game") }
                    }
                    else -> Unit
                }
            }
        },
        confirmButton = {}
    )
}
