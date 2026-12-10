package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.QuizCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.quizDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "cultura_quiz_prefs"
)

interface QuizScoreStore {
    val bestScoresFlow: Flow<Map<QuizCategory, Int>>
    val isDarkThemeFlow: Flow<Boolean>
    suspend fun recordScoreIfBest(category: QuizCategory, score: Int): Boolean
    suspend fun setDarkTheme(isDark: Boolean)
}

class DataStoreQuizScoreRepository(
    private val context: Context
) : QuizScoreStore {

    private val darkThemeKey = booleanPreferencesKey("is_dark_theme")

    private fun bestScoreKey(category: QuizCategory): Preferences.Key<Int> =
        intPreferencesKey("best_score_${category.storageKey}")

    override val bestScoresFlow: Flow<Map<QuizCategory, Int>> =
        context.quizDataStore.data.map { prefs ->
            QuizCategory.entries.associateWith { category ->
                prefs[bestScoreKey(category)] ?: 0
            }
        }

    override val isDarkThemeFlow: Flow<Boolean> =
        context.quizDataStore.data.map { prefs ->
            prefs[darkThemeKey] ?: true
        }

    override suspend fun recordScoreIfBest(category: QuizCategory, score: Int): Boolean {
        var isNewRecord = false
        context.quizDataStore.edit { prefs ->
            val key = bestScoreKey(category)
            val currentBest = prefs[key] ?: 0
            if (score > currentBest) {
                prefs[key] = score
                isNewRecord = true
            }
            // Also keep overall 'ALL' record updated if any game beats it, or keep category-specific separate?
            // Keeping per-category separate ensures selecting 'Toutes' shows best 'Toutes' score,
            // while HomeScreen also shows overall maximum across all categories.
        }
        return isNewRecord
    }

    override suspend fun setDarkTheme(isDark: Boolean) {
        context.quizDataStore.edit { prefs ->
            prefs[darkThemeKey] = isDark
        }
    }
}
