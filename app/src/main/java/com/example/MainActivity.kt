package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.DataStoreQuizScoreRepository
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ResultScreen
import com.example.ui.theme.CulturaQuizTheme
import com.example.viewmodel.QuizRoute
import com.example.viewmodel.QuizViewModel
import com.example.viewmodel.QuizViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current.applicationContext
            val repository = remember(context) { DataStoreQuizScoreRepository(context) }
            val quizViewModel: QuizViewModel = viewModel(
                factory = QuizViewModelFactory(repository)
            )
            val uiState by quizViewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(uiState.isDarkTheme) {
                val transparent = Color.Transparent.toArgb()
                if (uiState.isDarkTheme) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(transparent),
                        navigationBarStyle = SystemBarStyle.dark(transparent)
                    )
                } else {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(transparent, transparent),
                        navigationBarStyle = SystemBarStyle.light(transparent, transparent)
                    )
                }
            }

            CulturaQuizTheme(darkTheme = uiState.isDarkTheme) {
                CulturaQuizApp(
                    viewModel = quizViewModel
                )
            }
        }
    }
}

@Composable
fun CulturaQuizApp(viewModel: QuizViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AnimatedContent(
        targetState = uiState.route,
        transitionSpec = {
            (slideInHorizontally(
                animationSpec = tween(320, easing = FastOutSlowInEasing),
                initialOffsetX = { width -> width / 4 }
            ) + fadeIn(tween(260))) togetherWith (slideOutHorizontally(
                animationSpec = tween(260, easing = FastOutSlowInEasing),
                targetOffsetX = { width -> -width / 4 }
            ) + fadeOut(tween(200)))
        },
        label = "screen_navigation"
    ) { route ->
        when (route) {
            QuizRoute.Home -> HomeScreen(
                uiState = uiState,
                onSelectCategory = viewModel::selectCategory,
                onSelectDifficulty = viewModel::selectDifficulty,
                onToggleTheme = viewModel::toggleTheme,
                onStartQuiz = viewModel::startQuiz
            )

            QuizRoute.Playing -> QuizScreen(
                uiState = uiState,
                onSelectAnswer = viewModel::selectAnswer,
                onNextQuestion = viewModel::nextQuestion,
                onRequestQuit = viewModel::requestQuitQuiz,
                onDismissQuitDialog = viewModel::dismissQuitDialog,
                onConfirmQuit = viewModel::returnHome
            )

            QuizRoute.Results -> ResultScreen(
                uiState = uiState,
                onReplay = viewModel::startQuiz,
                onReturnHome = viewModel::returnHome
            )
        }
    }
}
