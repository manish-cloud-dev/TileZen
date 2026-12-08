package com.example.tilezen.viewmodel

import androidx.lifecycle.ViewModel
import com.example.tilezen.engine.LevelGenerator
import com.example.tilezen.model.GameStatus
import com.example.tilezen.model.GameUiState
import com.example.tilezen.model.Tile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GameViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    init { startLevel(1, resetScore = true) }

    fun startLevel(level: Int, resetScore: Boolean = false) {
        val tiles = LevelGenerator.generateLevel(level)
        _uiState.update {
            it.copy(
                level = level,
                score = if (resetScore) 0 else it.score,
                boardTiles = tiles,
                trayTiles = emptyList(),
                undoCount = 3,
                hintCount = 3,
                shuffleCount = 3,
                status = GameStatus.PLAYING
            )
        }
    }

    fun onTileTap(tile: Tile) {
        val current = _uiState.value
        if (current.status != GameStatus.PLAYING || tile.isBlocked || current.trayTiles.size >= 5) return

        val remainingBoard = LevelGenerator.recomputeBlockedState(current.boardTiles.filterNot { it.id == tile.id })
        val updatedTray = current.trayTiles + tile
        val matchIndex = updatedTray.dropLast(1).indexOfFirst { it.type == tile.type }

        val (finalTray, bonus) = if (matchIndex >= 0) {
            updatedTray.filterIndexed { idx, _ -> idx != matchIndex && idx != updatedTray.lastIndex } to 100
        } else {
            updatedTray to 0
        }

        val nextStatus = when {
            remainingBoard.isEmpty() && finalTray.isEmpty() -> GameStatus.LEVEL_COMPLETE
            finalTray.size >= 5 -> GameStatus.GAME_OVER
            else -> GameStatus.PLAYING
        }

        _uiState.update {
            it.copy(
                boardTiles = remainingBoard,
                trayTiles = finalTray,
                score = it.score + bonus,
                status = nextStatus
            )
        }
    }

    fun useUndo() {
        val current = _uiState.value
        if (current.undoCount <= 0 || current.trayTiles.isEmpty() || current.status != GameStatus.PLAYING) return
        val lastTile = current.trayTiles.last()
        val restoredBoard = LevelGenerator.recomputeBlockedState(current.boardTiles + lastTile)
        _uiState.update {
            it.copy(
                boardTiles = restoredBoard,
                trayTiles = current.trayTiles.dropLast(1),
                undoCount = it.undoCount - 1
            )
        }
    }

    fun useHint() {
        val current = _uiState.value
        if (current.hintCount <= 0 || current.status != GameStatus.PLAYING) return
        val unblocked = current.boardTiles.filterNot { it.isBlocked }
        val trayMatch = unblocked.firstOrNull { b -> current.trayTiles.any { t -> t.type == b.type } }
        if (trayMatch != null) {
            _uiState.update { it.copy(hintCount = it.hintCount - 1) }
            onTileTap(trayMatch)
            return
        }
        val pair = unblocked.groupBy { it.type }.values.firstOrNull { it.size >= 2 }
        if (pair != null && current.trayTiles.size <= 3) {
            _uiState.update { it.copy(hintCount = it.hintCount - 1) }
            onTileTap(pair[0])
            onTileTap(pair[1])
        }
    }

    fun useShuffle() {
        val current = _uiState.value
        if (current.shuffleCount <= 0 || current.boardTiles.size < 2 || current.status != GameStatus.PLAYING) return
        val shuffledTypes = current.boardTiles.map { it.type }.shuffled()
        val updatedBoard = current.boardTiles.mapIndexed { idx, tile -> tile.copy(type = shuffledTypes[idx]) }
        _uiState.update {
            it.copy(boardTiles = updatedBoard, shuffleCount = it.shuffleCount - 1)
        }
    }

    fun setPaused(paused: Boolean) {
        _uiState.update {
            if (it.status == GameStatus.PLAYING || it.status == GameStatus.PAUSED) {
                it.copy(status = if (paused) GameStatus.PAUSED else GameStatus.PLAYING)
            } else it
        }
    }
}
