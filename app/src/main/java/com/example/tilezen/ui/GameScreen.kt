package com.example.tilezen.ui

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tilezen.ui.components.*
import com.example.tilezen.viewmodel.GameViewModel

@Composable
fun GameScreen(gameViewModel: GameViewModel = viewModel()) {
    val state by gameViewModel.uiState.collectAsState()
    val activity = LocalContext.current as? Activity

    Box(modifier = Modifier.fillMaxSize()) {
        ScenicBackground()
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            TopHudBar(
                level = state.level,
                score = state.score,
                onPauseClick = { gameViewModel.setPaused(true) }
            )
            TileBoard(
                tiles = state.boardTiles,
                onTileClick = { gameViewModel.onTileTap(it) },
                modifier = Modifier.weight(1f).fillMaxWidth()
            )
            CollectionTray(trayTiles = state.trayTiles)
            BoosterBar(
                undoCount = state.undoCount,
                hintCount = state.hintCount,
                shuffleCount = state.shuffleCount,
                onUndo = { gameViewModel.useUndo() },
                onHint = { gameViewModel.useHint() },
                onShuffle = { gameViewModel.useShuffle() }
            )
        }
        GameStatusDialog(
            status = state.status,
            level = state.level,
            score = state.score,
            onResume = { gameViewModel.setPaused(false) },
            onRestart = { gameViewModel.startLevel(state.level, resetScore = false) },
            onNextLevel = { gameViewModel.startLevel(state.level + 1, resetScore = false) },
            onQuit = { activity?.finish() }
        )
    }
}
