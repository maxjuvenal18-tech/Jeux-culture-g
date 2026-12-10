package com.example

import com.example.data.QuestionBank
import com.example.data.QuizScoreStore
import com.example.model.Difficulty
import com.example.model.QuizCategory
import com.example.model.QuizQuestion
import com.example.viewmodel.QuizRoute
import com.example.viewmodel.QuizViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlin.random.Random

private class FakeQuizScoreStore : QuizScoreStore {
    private val scores = MutableStateFlow(QuizCategory.entries.associateWith { 0 })
    private val darkTheme = MutableStateFlow(true)

    override val bestScoresFlow: Flow<Map<QuizCategory, Int>> = scores
    override val isDarkThemeFlow: Flow<Boolean> = darkTheme

    override suspend fun recordScoreIfBest(category: QuizCategory, score: Int): Boolean {
        val current = scores.value[category] ?: 0
        return if (score > current) {
            scores.value = scores.value.toMutableMap().apply { put(category, score) }
            true
        } else {
            false
        }
    }

    override suspend fun setDarkTheme(isDark: Boolean) {
        darkTheme.value = isDark
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class QuizLogicTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun questionBank_meetsMinimumAndIntegrityRules() {
        val all = QuestionBank.allQuestions
        assertTrue("Expected at least 30 questions", all.size >= 30)
        assertEquals(all.size, all.map { it.id }.toSet().size)

        all.forEach { q ->
            assertTrue("Question ${q.id} should not be ALL category", q.category != QuizCategory.ALL)
            assertEquals("Question ${q.id} must have 4 options", 4, q.options.size)
            assertTrue("Question ${q.id} correctIndex out of bounds", q.correctIndex in 0..3)
            assertTrue("Question ${q.id} explanation blank", q.explanation.isNotBlank())
        }
    }

    @Test
    fun questionBank_selectQuestions_returns10ForEveryCategoryAndDifficulty() {
        QuizCategory.entries.forEach { category ->
            Difficulty.entries.forEach { difficulty ->
                val selected = QuestionBank.selectQuestions(
                    category = category,
                    difficulty = difficulty,
                    random = Random(42)
                )
                assertEquals(
                    "Expected 10 questions for $category / $difficulty",
                    10,
                    selected.size
                )
                assertEquals(10, selected.map { it.id }.toSet().size)
                if (category != QuizCategory.ALL) {
                    assertTrue(selected.all { it.category == category })
                }
            }
        }
    }

    @Test
    fun quizViewModel_scoringAndSpeedBonusAndPersistenceWork() = runTest(testDispatcher) {
        val fakeStore = FakeQuizScoreStore()
        val fixedQuestions = (1..10).map { idx ->
            QuizQuestion(
                id = idx,
                category = QuizCategory.SCIENCE,
                difficulty = Difficulty.MEDIUM,
                question = "Question $idx ?",
                options = listOf("Bonne", "Faux1", "Faux2", "Faux3"),
                correctIndex = 0,
                explanation = "Explication $idx."
            )
        }

        val viewModel = QuizViewModel(
            scoreStore = fakeStore,
            questionSelector = { _, _ -> fixedQuestions }
        )
        advanceUntilIdle()

        viewModel.selectCategory(QuizCategory.SCIENCE)
        viewModel.selectDifficulty(Difficulty.MEDIUM)
        viewModel.startQuiz()

        assertEquals(QuizRoute.Playing, viewModel.uiState.value.route)
        assertEquals(10, viewModel.uiState.value.totalQuestions)

        // Answer Q1 after 3 seconds -> 12s remaining -> 100 + 120 = 220 pts
        advanceTimeBy(3_000L)
        testDispatcher.scheduler.runCurrent()
        viewModel.selectAnswer(0)
        assertTrue(viewModel.uiState.value.hasAnsweredCurrent)
        assertEquals(220, viewModel.uiState.value.lastPointsEarned)
        assertEquals(120, viewModel.uiState.value.lastSpeedBonus)
        assertEquals(220, viewModel.uiState.value.currentScore)

        // Answer Q2 wrong -> 0 pts
        viewModel.nextQuestion()
        viewModel.selectAnswer(1)
        assertEquals(0, viewModel.uiState.value.lastPointsEarned)
        assertEquals(220, viewModel.uiState.value.currentScore)

        // Let Q3 time out after 15 seconds
        viewModel.nextQuestion()
        advanceTimeBy(15_050L)
        assertTrue(viewModel.uiState.value.hasAnsweredCurrent)
        assertTrue(viewModel.uiState.value.isTimeUp)
        assertNull(viewModel.uiState.value.selectedOptionIndex)

        // Complete Q4..Q10 correctly immediately (15s remaining -> 250 pts each)
        for (i in 3 until 10) {
            viewModel.nextQuestion()
            viewModel.selectAnswer(0)
        }

        // Advance past last question to Results
        viewModel.nextQuestion()
        advanceUntilIdle()

        val resultState = viewModel.uiState.value
        assertEquals(QuizRoute.Results, resultState.route)
        assertEquals(10, resultState.answeredRecords.size)
        assertEquals(8, resultState.correctCount)
        assertEquals(80, resultState.successPercentage)
        // 220 + 0 + 0 + (7 * 250) = 1970
        assertEquals(1970, resultState.currentScore)
        assertTrue(resultState.isNewRecord)
        assertEquals(1970, resultState.bestScoresByCategory[QuizCategory.SCIENCE])
        assertFalse(resultState.bestScoresByCategory[QuizCategory.HISTORY] == 1970)
    }
}
