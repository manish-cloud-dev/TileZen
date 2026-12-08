package com.example.tilezen.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tilezen.audio.SoundManager
import com.example.tilezen.data.GamePreferences
import com.example.tilezen.engine.LevelGenerator
import com.example.tilezen.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = GamePreferences(application)
    private val sound = SoundManager()

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val saved = prefs.progressFlow.first()
            sound.isMuted = saved.isMuted
            _uiState.update {
                it.copy(
                    highScore = saved.highScore,
                    isMuted = saved.isMuted,
                    activeTheme = saved.theme
                )
            }
            startLevel(saved.level, resetScore = true)
        }
    }

    fun startLevel(level: Int, resetScore: Boolean = false) {
        val tiles = LevelGenerator.generateLevel(level)
        _uiState.update {
            it.copy(
                level = level,
                score = if (resetScore) 0 else it.score,
                boardTiles = tiles,
                trayTiles = emptyList(),
                flyingTile = null,
                undoCount = 3,
                hintCount = 3,
                shuffleCount = 3,
                status = GameStatus.PLAYING
            )
        }
    }

    fun onTileTap(tile: Tile) {
        val current = _uiState.value
        if (current.status != GameStatus.PLAYING || tile.isBlocked ||
            current.trayTiles.size >= 5 || current.flyingTile != null
        ) return

        sound.playTap()
        val remainingBoard = LevelGenerator.recomputeBlockedState(
            current.boardTiles.filterNot { it.id == tile.id }
        )
        val targetSlot = current.trayTiles.size

        _uiState.update {
            it.copy(
                boardTiles = remainingBoard,
                flyingTile = FlyingTileAnim(tile, targetSlot)
            )
        }

        viewModelScope.launch {
            delay(220L)
            commitTileToTray(tile)
        }
    }

    private suspend fun commitTileToTray(tile: Tile) {
        val current = _uiState.value
        val updatedTray = current.trayTiles + tile
        val matchIndex = updatedTray.dropLast(1).indexOfFirst { it.type == tile.type }

        val (finalTray, bonus) = if (matchIndex >= 0) {
            sound.playMatch()
            updatedTray.filterIndexed { idx, _ ->
                idx != matchIndex && idx != updatedTray.lastIndex
            } to 100
        } else {
            updatedTray to 0
        }

        val newScore = current.score + bonus
        val newHighScore = maxOf(current.highScore, newScore)
        val boostersRemaining = current.undoCount + current.hintCount + current.shuffleCount
        val stars = when {
            boostersRemaining >= 8 -> 3
            boostersRemaining >= 5 -> 2
            else -> 1
        }

        val nextStatus = when {
            current.boardTiles.isEmpty() && finalTray.isEmpty() -> {
                sound.playWin()
                prefs.saveProgress(current.level + 1, newScore)
                GameStatus.LEVEL_COMPLETE
            }
            finalTray.size >= 5 -> {
                sound.playGameOver()
                prefs.saveProgress(current.level, newScore)
                GameStatus.GAME_OVER
            }
            else -> GameStatus.PLAYING
        }

        _uiState.update {
            it.copy(
                trayTiles = finalTray,
                flyingTile = null,
                score = newScore,
                highScore = newHighScore,
                starsEarned = stars,
                status = nextStatus
            )
        }
    }

    fun toggleMute() {
        val nextMuted = !_uiState.value.isMuted
        sound.isMuted = nextMuted
        _uiState.update { it.copy(isMuted = nextMuted) }
        viewModelScope.launch { prefs.setMuted(nextMuted) }
    }

    fun cycleTheme() {
        val themes = GameTheme.entries
        val nextTheme = themes[(themes.indexOf(_uiState.value.activeTheme) + 1) % themes.size]
        _uiState.update { it.copy(activeTheme = nextTheme) }
        viewModelScope.launch { prefs.setTheme(nextTheme) }
    }

    fun useUndo() {
        val current = _uiState.value
        if (current.undoCount <= 0 || current.trayTiles.isEmpty() || current.status != GameStatus.PLAYING) return
        sound.playTap()
        val lastTile = current.trayTiles.last()
        _uiState.update {
            it.copy(
                boardTiles = LevelGenerator.recomputeBlockedState(current.boardTiles + lastTile),
                trayTiles = current.trayTiles.dropLast(1),
                undoCount = it.undoCount - 1
            )
        }
    }

    fun useHint() {
        val current = _uiState.value
        if (current.hintCount <= 0 || current.status != GameStatus.PLAYING || current.flyingTile != null) return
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
            viewModelScope.launch {
                onTileTap(pair[0])
                delay(260L)
                onTileTap(pair[1])
            }
        }
    }

    fun useShuffle() {
        val current = _uiState.value
        if (current.shuffleCount <= 0 || current.boardTiles.size < 2 || current.status != GameStatus.PLAYING) return
        sound.playTap()
        val shuffledTypes = current.boardTiles.map { it.type }.shuffled()
        val updatedBoard = current.boardTiles.mapIndexed { idx, tile -> tile.copy(type = shuffledTypes[idx]) }
        _uiState.update { it.copy(boardTiles = updatedBoard, shuffleCount = it.shuffleCount - 1) }
    }

    fun setPaused(paused: Boolean) {
        _uiState.update {
            if (it.status == GameStatus.PLAYING || it.status == GameStatus.PAUSED) {
                it.copy(status = if (paused) GameStatus.PAUSED else GameStatus.PLAYING)
            } else it
        }
    }

    override fun onCleared() {
        super.onCleared()
        sound.release()
    }
}
