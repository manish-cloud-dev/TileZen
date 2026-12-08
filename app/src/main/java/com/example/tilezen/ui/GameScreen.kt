package package com.example.tilezen.ui

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tilezen.ui.components.*
import com.example.tilezen.viewmodel.GameViewModel

@Composable
fun GameScreen(gameViewModel: GameViewModel = viewModel()) {
    val state by gameViewModel.uiState.collectAsState()
    val activity = LocalContext.current as? Activity
    val density = LocalDensity.current

    var boardOrigin by remember { mutableStateOf(Offset.Zero) }
    var boardTileSizePx by remember { mutableFloatStateOf(0f) }
    var trayOrigin by remember { mutableStateOf(Offset.Zero) }
    val traySlotWidthPx = with(density) { 60.dp.toPx() }

    Box(modifier = Modifier.fillMaxSize()) {
        ScenicBackground(theme = state.activeTheme)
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
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .onGloballyPositioned { coords ->
                        boardOrigin = coords.positionInRoot() + Offset(
                            with(density) { 16.dp.toPx() },
                            with(density) { 8.dp.toPx() }
                        )
                        val availW = coords.size.width - with(density) { 32.dp.toPx() }
                        val availH = coords.size.height - with(density) { 16.dp.toPx() }
                        boardTileSizePx = minOf(availW / 5f, availH / 6f)
                            .coerceAtMost(with(density) { 64.dp.toPx() })
                    }
            ) {
                TileBoard(
                    tiles = state.boardTiles,
                    theme = state.activeTheme,
                    onTileClick = { gameViewModel.onTileTap(it) },
                    modifier = Modifier.fillMaxSize()
                )
            }
            Box(
                modifier = Modifier.onGloballyPositioned { coords ->
                    trayOrigin = coords.positionInRoot() + Offset(
                        with(density) { 28.dp.toPx() },
                        with(density) { 8.dp.toPx() }
                    )
                }
            ) {
                CollectionTray(trayTiles = state.trayTiles, theme = state.activeTheme)
            }
            BoosterBar(
                undoCount = state.undoCount,
                hintCount = state.hintCount,
                shuffleCount = state.shuffleCount,
                onUndo = { gameViewModel.useUndo() },
                onHint = { gameViewModel.useHint() },
                onShuffle = { gameViewModel.useShuffle() }
            )
        }
        FlyingTileOverlay(
            flyingTile = state.flyingTile,
            theme = state.activeTheme,
            boardOrigin = boardOrigin,
            boardTileSizePx = boardTileSizePx,
            trayOrigin = trayOrigin,
            traySlotWidthPx = traySlotWidthPx
        )
        GameStatusDialog(
            status = state.status,
            level = state.level,
            score = state.score,
            highScore = state.highScore,
            starsEarned = state.starsEarned,
            activeTheme = state.activeTheme,
            isMuted = state.isMuted,
            onCycleTheme = { gameViewModel.cycleTheme() },
            onToggleMute = { gameViewModel.toggleMute() },
            onResume = { gameViewModel.setPaused(false) },
            onRestart = { gameViewModel.startLevel(state.level, resetScore = false) },
            onNextLevel = { gameViewModel.startLevel(state.level + 1, resetScore = false) },
            onQuit = { activity?.finish() }
        )
    }
}


import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tilezen.ui.components.*
import com.example.tilezen.viewmodel.GameViewModel

@Composable
fun GameScreen(gameViewModel: GameViewModel = viewModel()) {
    val state by gameViewModel.uiState.collectAsState()
    val activity = LocalContext.current as? Activity
    val density = LocalDensity.current

    var boardOrigin by remember { mutableStateOf(Offset.Zero) }
    var boardTileSizePx by remember { mutableFloatStateOf(0f) }
    var trayOrigin by remember { mutableStateOf(Offset.Zero) }
    val traySlotWidthPx = with(density) { 60.dp.toPx() }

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
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .onGloballyPositioned { coords ->
                        boardOrigin = coords.positionInRoot() + Offset(
                            with(density) { 16.dp.toPx() },
                            with(density) { 8.dp.toPx() }
                        )
                        val availW = coords.size.width - with(density) { 32.dp.toPx() }
                        val availH = coords.size.height - with(density) { 16.dp.toPx() }
                        boardTileSizePx = minOf(availW / 5f, availH / 6f)
                            .coerceAtMost(with(density) { 64.dp.toPx() })
                    }
            ) {
                TileBoard(
                    tiles = state.boardTiles,
                    onTileClick = { gameViewModel.onTileTap(it) },
                    modifier = Modifier.fillMaxSize()
                )
            }
            Box(
                modifier = Modifier.onGloballyPositioned { coords ->
                    trayOrigin = coords.positionInRoot() + Offset(
                        with(density) { 28.dp.toPx() },
                        with(density) { 8.dp.toPx() }
                    )
                }
            ) {
                CollectionTray(trayTiles = state.trayTiles)
            }
            BoosterBar(
                undoCount = state.undoCount,
                hintCount = state.hintCount,
                shuffleCount = state.shuffleCount,
                onUndo = { gameViewModel.useUndo() },
                onHint = { gameViewModel.useHint() },
                onShuffle = { gameViewModel.useShuffle() }
            )
        }
        FlyingTileOverlay(
            flyingTile = state.flyingTile,
            boardOrigin = boardOrigin,
            boardTileSizePx = boardTileSizePx,
            trayOrigin = trayOrigin,
            traySlotWidthPx = traySlotWidthPx
        )
        GameStatusDialog(
            status = state.status,
            level = state.level,
            score = state.score,
            highScore = state.highScore,
            isMuted = state.isMuted,
            onToggleMute = { gameViewModel.toggleMute() },
            onResume = { gameViewModel.setPaused(false) },
            onRestart = { gameViewModel.startLevel(state.level, resetScore = false) },
            onNextLevel = { gameViewModel.startLevel(state.level + 1, resetScore = false) },
            onQuit = { activity?.finish() }
        )
    }
}
