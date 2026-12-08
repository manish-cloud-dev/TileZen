package com.example.tilezen.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.example.tilezen.model.GameTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "tilezen_prefs")

data class SavedProgress(
    val level: Int = 1,
    val highScore: Int = 0,
    val isMuted: Boolean = false,
    val theme: GameTheme = GameTheme.NATURE
)

class GamePreferences(private val context: Context) {
    private val KEY_LEVEL = intPreferencesKey("saved_level")
    private val KEY_HIGH_SCORE = intPreferencesKey("high_score")
    private val KEY_MUTED = booleanPreferencesKey("is_muted")
    private val KEY_THEME = stringPreferencesKey("active_theme")

    val progressFlow: Flow<SavedProgress> = context.dataStore.data.map { prefs ->
        val themeName = prefs[KEY_THEME] ?: GameTheme.NATURE.name
        val theme = runCatching { GameTheme.valueOf(themeName) }.getOrDefault(GameTheme.NATURE)
        SavedProgress(
            level = prefs[KEY_LEVEL] ?: 1,
            highScore = prefs[KEY_HIGH_SCORE] ?: 0,
            isMuted = prefs[KEY_MUTED] ?: false,
            theme = theme
        )
    }

    suspend fun saveProgress(level: Int, score: Int) {
        context.dataStore.edit { prefs ->
            prefs[KEY_LEVEL] = level
            val currentHigh = prefs[KEY_HIGH_SCORE] ?: 0
            if (score > currentHigh) prefs[KEY_HIGH_SCORE] = score
        }
    }

    suspend fun setMuted(muted: Boolean) {
        context.dataStore.edit { prefs -> prefs[KEY_MUTED] = muted }
    }

    suspend fun setTheme(theme: GameTheme) {
        context.dataStore.edit { prefs -> prefs[KEY_THEME] = theme.name }
    }
}
