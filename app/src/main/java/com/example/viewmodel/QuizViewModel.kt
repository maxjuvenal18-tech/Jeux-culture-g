package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.QuestionBank
import com.example.data.QuizScoreStore
import com.example.model.AnsweredQuestionRecord
import com.example.model.Difficulty
import com.example.model.QuizCategory
import com.example.model.QuizQuestion
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface QuizRoute {
    data object Home : QuizRoute
    data object Playing : QuizRoute
    data object Results : QuizRoute
}

data class QuizUiState(
    val route: QuizRoute = QuizRoute.Home,
    val selectedCategory: QuizCategory = QuizCategory.ALL,
    val selectedDifficulty: Difficulty = Difficulty.MEDIUM,
    val bestScoresByCategory: Map<QuizCategory, Int> = emptyMap(),
    val isDarkTheme: Boolean = true,
    val questions: List<QuizQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val remainingTimeMs: Long = QuizViewModel.QUESTION_DURATION_MS,
    val selectedOptionIndex: Int? = null,
    val hasAnsweredCurrent: Boolean = false,
    val isTimeUp: Boolean = false,
    val currentScore: Int = 0,
    val lastPointsEarned: Int = 0,
    val lastSpeedBonus: Int = 0,
    val answeredRecords: List<AnsweredQuestionRecord> = emptyList(),
    val isNewRecord: Boolean = false,
    val showQuitConfirmDialog: Boolean = false
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentQuestionIndex)

    val totalQuestions: Int
        get() = questions.size

    val selectedCategoryBestScore: Int
        get() = bestScoresByCategory[selectedCategory] ?: 0

    val overallBestScore: Int
        get() = bestScoresByCategory.values.maxOrNull() ?: 0

    val remainingSeconds: Int
        get() = ((remainingTimeMs + 999L) / 1000L).toInt().coerceIn(0, 15)

    val timerProgress: Float
        get() = (remainingTimeMs.toFloat() / QuizViewModel.QUESTION_DURATION_MS.toFloat()).coerceIn(0f, 1f)

    val correctCount: Int
        get() = answeredRecords.count { it.isCorrect }

    val successPercentage: Int
        get() = if (answeredRecords.isEmpty()) 0 else (correctCount * 100) / answeredRecords.size
}

class QuizViewModel(
    private val scoreStore: QuizScoreStore,
    private val questionSelector: (QuizCategory, Difficulty) -> List<QuizQuestion> = { cat, diff ->
        QuestionBank.selectQuestions(cat, diff)
    }
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            scoreStore.bestScoresFlow.collect { scores ->
                _uiState.update { it.copy(bestScoresByCategory = scores) }
            }
        }
        viewModelScope.launch {
            scoreStore.isDarkThemeFlow.collect { isDark ->
                _uiState.update { it.copy(isDarkTheme = isDark) }
            }
        }
    }

    fun selectCategory(category: QuizCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun selectDifficulty(difficulty: Difficulty) {
        _uiState.update { it.copy(selectedDifficulty = difficulty) }
    }

    fun toggleTheme() {
        val nextDark = !_uiState.value.isDarkTheme
        _uiState.update { it.copy(isDarkTheme = nextDark) }
        viewModelScope.launch {
            scoreStore.setDarkTheme(nextDark)
        }
    }

    fun startQuiz() {
        val state = _uiState.value
        val selectedQuestions = questionSelector(state.selectedCategory, state.selectedDifficulty)
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                route = QuizRoute.Playing,
                questions = selectedQuestions,
                currentQuestionIndex = 0,
                remainingTimeMs = QUESTION_DURATION_MS,
                selectedOptionIndex = null,
                hasAnsweredCurrent = false,
                isTimeUp = false,
                currentScore = 0,
                lastPointsEarned = 0,
                lastSpeedBonus = 0,
                answeredRecords = emptyList(),
                isNewRecord = false,
                showQuitConfirmDialog = false
            )
        }
        startQuestionTimer()
    }

    fun selectAnswer(optionIndex: Int) {
        val state = _uiState.value
        if (state.route != QuizRoute.Playing || state.hasAnsweredCurrent) return
        val question = state.currentQuestion ?: return

        timerJob?.cancel()

        val remainingSecs = state.remainingSeconds
        val isCorrect = optionIndex == question.correctIndex
        val speedBonus = if (isCorrect) remainingSecs * SPEED_BONUS_PER_SECOND else 0
        val earned = if (isCorrect) BASE_POINTS_PER_CORRECT + speedBonus else 0

        val record = AnsweredQuestionRecord(
            question = question,
            selectedIndex = optionIndex,
            isCorrect = isCorrect,
            pointsEarned = earned,
            speedBonusEarned = speedBonus,
            remainingSeconds = remainingSecs
        )

        _uiState.update {
            it.copy(
                selectedOptionIndex = optionIndex,
                hasAnsweredCurrent = true,
                isTimeUp = false,
                currentScore = it.currentScore + earned,
                lastPointsEarned = earned,
                lastSpeedBonus = speedBonus,
                answeredRecords = it.answeredRecords + record
            )
        }
    }

    fun nextQuestion() {
        val state = _uiState.value
        if (!state.hasAnsweredCurrent) return

        val nextIndex = state.currentQuestionIndex + 1
        if (nextIndex < state.questions.size) {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = nextIndex,
                    remainingTimeMs = QUESTION_DURATION_MS,
                    selectedOptionIndex = null,
                    hasAnsweredCurrent = false,
                    isTimeUp = false,
                    lastPointsEarned = 0,
                    lastSpeedBonus = 0
                )
            }
            startQuestionTimer()
        } else {
            finishQuiz()
        }
    }

    private fun finishQuiz() {
        timerJob?.cancel()
        val finalScore = _uiState.value.currentScore
        val category = _uiState.value.selectedCategory

        _uiState.update {
            it.copy(route = QuizRoute.Results)
        }

        viewModelScope.launch {
            val isNew = scoreStore.recordScoreIfBest(category, finalScore)
            _uiState.update { it.copy(isNewRecord = isNew) }
        }
    }

    fun requestQuitQuiz() {
        _uiState.update { it.copy(showQuitConfirmDialog = true) }
    }

    fun dismissQuitDialog() {
        _uiState.update { it.copy(showQuitConfirmDialog = false) }
    }

    fun returnHome() {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                route = QuizRoute.Home,
                showQuitConfirmDialog = false,
                questions = emptyList(),
                answeredRecords = emptyList(),
                currentScore = 0
            )
        }
    }

    private fun startQuestionTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_uiState.value.remainingTimeMs > 0L && !_uiState.value.hasAnsweredCurrent) {
                delay(TIMER_TICK_MS)
                val current = _uiState.value
                if (current.hasAnsweredCurrent || current.route != QuizRoute.Playing) break
                val nextRemaining = (current.remainingTimeMs - TIMER_TICK_MS).coerceAtLeast(0L)
                _uiState.update { it.copy(remainingTimeMs = nextRemaining) }
                if (nextRemaining == 0L) {
                    onTimeExpired()
                    break
                }
            }
        }
    }

    private fun onTimeExpired() {
        val state = _uiState.value
        if (state.hasAnsweredCurrent) return
        val question = state.currentQuestion ?: return

        val record = AnsweredQuestionRecord(
            question = question,
            selectedIndex = null,
            isCorrect = false,
            pointsEarned = 0,
            speedBonusEarned = 0,
            remainingSeconds = 0
        )

        _uiState.update {
            it.copy(
                selectedOptionIndex = null,
                hasAnsweredCurrent = true,
                isTimeUp = true,
                lastPointsEarned = 0,
                lastSpeedBonus = 0,
                answeredRecords = it.answeredRecords + record
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }

    companion object {
        const val QUESTION_DURATION_MS = 15_000L
        const val TIMER_TICK_MS = 50L
        const val BASE_POINTS_PER_CORRECT = 100
        const val SPEED_BONUS_PER_SECOND = 10
    }
}

class QuizViewModelFactory(
    private val scoreStore: QuizScoreStore
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            return QuizViewModel(scoreStore) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
