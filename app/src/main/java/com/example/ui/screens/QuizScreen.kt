package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.QuizQuestion
import com.example.ui.theme.CulturaTheme
import com.example.viewmodel.QuizUiState

@Composable
fun QuizScreen(
    uiState: QuizUiState,
    onSelectAnswer: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onRequestQuit: () -> Unit,
    onDismissQuitDialog: () -> Unit,
    onConfirmQuit: () -> Unit
) {
    BackHandler {
        onRequestQuit()
    }

    if (uiState.showQuitConfirmDialog) {
        AlertDialog(
            onDismissRequest = onDismissQuitDialog,
            title = {
                Text(
                    text = stringResource(R.string.quit_dialog_title),
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.quit_dialog_message),
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = onConfirmQuit,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    )
                ) {
                    Text(stringResource(R.string.quit_dialog_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissQuitDialog) {
                    Text(stringResource(R.string.quit_dialog_cancel))
                }
            }
        )
    }

    val extendedColors = CulturaTheme.colors
    val animatedScore by animateIntAsState(
        targetValue = uiState.currentScore,
        animationSpec = tween(durationMillis = 320),
        label = "quiz_score"
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                // Top Bar: Back, Question counter, Live score
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onRequestQuit,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("quit_quiz_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, extendedColors.cardBorder)
                    ) {
                        Text(
                            text = "${uiState.currentQuestionIndex + 1}/${uiState.totalQuestions}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier
                                .padding(horizontal = 16.dp, vertical = 6.dp)
                                .testTag("question_counter")
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = extendedColors.goldContainer,
                        border = BorderStroke(1.dp, extendedColors.goldAccent.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = extendedColors.goldAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = stringResource(R.string.score_points_format, animatedScore),
                                style = MaterialTheme.typography.labelLarge,
                                color = extendedColors.goldAccent,
                                modifier = Modifier.testTag("current_score")
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 15-second Visual Timer Bar
                TimerProgressBar(
                    progress = uiState.timerProgress,
                    remainingSeconds = uiState.remainingSeconds,
                    hasAnswered = uiState.hasAnsweredCurrent
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Main Scrollable Question + Options Area
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    AnimatedContent(
                        targetState = uiState.currentQuestionIndex,
                        transitionSpec = {
                            (slideInHorizontally(
                                animationSpec = tween(280, easing = FastOutSlowInEasing),
                                initialOffsetX = { fullWidth -> fullWidth / 3 }
                            ) + fadeIn(tween(240))) togetherWith (slideOutHorizontally(
                                animationSpec = tween(220, easing = FastOutSlowInEasing),
                                targetOffsetX = { fullWidth -> -fullWidth / 3 }
                            ) + fadeOut(tween(180)))
                        },
                        label = "question_transition"
                    ) { questionIdx ->
                        val question = uiState.questions.getOrNull(questionIdx)
                        if (question != null) {
                            QuestionContentBlock(
                                question = question,
                                selectedOptionIndex = if (questionIdx == uiState.currentQuestionIndex) {
                                    uiState.selectedOptionIndex
                                } else {
                                    null
                                },
                                hasAnswered = if (questionIdx == uiState.currentQuestionIndex) {
                                    uiState.hasAnsweredCurrent
                                } else {
                                    false
                                },
                                onSelectAnswer = onSelectAnswer
                            )
                        }
                    }

                    // Pedagogical explanation + Next button
                    AnimatedVisibility(
                        visible = uiState.hasAnsweredCurrent && uiState.currentQuestion != null,
                        enter = fadeIn(tween(220)) +
                            expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) +
                            slideInVertically(initialOffsetY = { it / 4 }),
                        exit = fadeOut(tween(150)) + shrinkVertically()
                    ) {
                        val question = uiState.currentQuestion
                        if (question != null) {
                            ExplanationAndNextCard(
                                isCorrect = uiState.selectedOptionIndex == question.correctIndex,
                                isTimeUp = uiState.isTimeUp,
                                pointsEarned = uiState.lastPointsEarned,
                                speedBonus = uiState.lastSpeedBonus,
                                explanation = question.explanation,
                                isLastQuestion = uiState.currentQuestionIndex + 1 >= uiState.totalQuestions,
                                onNextQuestion = onNextQuestion
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }
    }
}

@Composable
private fun TimerProgressBar(
    progress: Float,
    remainingSeconds: Int,
    hasAnswered: Boolean
) {
    val extendedColors = CulturaTheme.colors
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 80),
        label = "timer_progress"
    )

    val timerColor by animateColorAsState(
        targetValue = when {
            hasAnswered -> MaterialTheme.colorScheme.outline
            remainingSeconds <= 4 -> extendedColors.wrong
            remainingSeconds <= 8 -> extendedColors.goldAccent
            else -> MaterialTheme.colorScheme.primary
        },
        animationSpec = tween(250),
        label = "timer_color"
    )

    val pulseScale by animateFloatAsState(
        targetValue = if (!hasAnswered && remainingSeconds in 1..4) 1.07f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "timer_pulse"
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(10.dp)
                .clip(RoundedCornerShape(50))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(animatedProgress)
                    .clip(RoundedCornerShape(50))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                timerColor
                            )
                        )
                    )
            )
        }

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = timerColor.copy(alpha = 0.16f),
            border = BorderStroke(1.dp, timerColor.copy(alpha = 0.6f)),
            modifier = Modifier.scale(pulseScale)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Timer,
                    contentDescription = stringResource(R.string.cd_timer),
                    tint = timerColor,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = stringResource(R.string.seconds_format, remainingSeconds),
                    style = MaterialTheme.typography.labelLarge,
                    color = timerColor,
                    modifier = Modifier.testTag("timer_text")
                )
            }
        }
    }
}

@Composable
private fun QuestionContentBlock(
    question: QuizQuestion,
    selectedOptionIndex: Int?,
    hasAnswered: Boolean,
    onSelectAnswer: (Int) -> Unit
) {
    val extendedColors = CulturaTheme.colors
    val optionLetters = listOf("A", "B", "C", "D")

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Question Card centered visually
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(1.dp, extendedColors.cardBorder),
            tonalElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = question.category.shortName,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = extendedColors.goldContainer
                    ) {
                        Text(
                            text = question.difficulty.displayName,
                            style = MaterialTheme.typography.labelMedium,
                            color = extendedColors.onGoldContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }

                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.testTag("question_text")
                )
            }
        }

        // 4 QCM Options
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            question.options.forEachIndexed { index, optionText ->
                val isSelected = selectedOptionIndex == index
                val isCorrectOption = index == question.correctIndex

                val showAsCorrect = hasAnswered && isCorrectOption
                val showAsWrong = hasAnswered && isSelected && !isCorrectOption
                val isDimmed = hasAnswered && !showAsCorrect && !showAsWrong

                val bgColor by animateColorAsState(
                    targetValue = when {
                        showAsCorrect -> extendedColors.correctContainer
                        showAsWrong -> extendedColors.wrongContainer
                        else -> MaterialTheme.colorScheme.surfaceContainer
                    },
                    animationSpec = tween(250),
                    label = "option_bg_$index"
                )
                val borderColor by animateColorAsState(
                    targetValue = when {
                        showAsCorrect -> extendedColors.correct
                        showAsWrong -> extendedColors.wrong
                        else -> extendedColors.cardBorder
                    },
                    animationSpec = tween(250),
                    label = "option_border_$index"
                )
                val badgeBg by animateColorAsState(
                    targetValue = when {
                        showAsCorrect -> extendedColors.correct
                        showAsWrong -> extendedColors.wrong
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    },
                    animationSpec = tween(250),
                    label = "badge_bg_$index"
                )
                val badgeTextColor = when {
                    showAsCorrect || showAsWrong -> Color.White
                    else -> MaterialTheme.colorScheme.primary
                }
                val optionTextColor = when {
                    showAsCorrect -> extendedColors.onCorrectContainer
                    showAsWrong -> extendedColors.onWrongContainer
                    else -> MaterialTheme.colorScheme.onSurface
                }
                val scale by animateFloatAsState(
                    targetValue = if (isSelected) 0.985f else 1f,
                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                    label = "option_scale_$index"
                )

                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = bgColor,
                    border = BorderStroke(
                        width = if (showAsCorrect || showAsWrong) 2.dp else 1.dp,
                        color = borderColor
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .scale(scale)
                        .alpha(if (isDimmed) 0.55f else 1f)
                        .clip(MaterialTheme.shapes.medium)
                        .clickable(enabled = !hasAnswered) { onSelectAnswer(index) }
                        .minimumInteractiveComponentSize()
                        .testTag("answer_option_$index")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(badgeBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = optionLetters.getOrElse(index) { "?" },
                                style = MaterialTheme.typography.labelLarge,
                                color = badgeTextColor
                            )
                        }

                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = optionTextColor,
                            modifier = Modifier.weight(1f)
                        )

                        if (showAsCorrect) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = stringResource(R.string.cd_correct_icon),
                                tint = extendedColors.correct,
                                modifier = Modifier.size(22.dp)
                            )
                        } else if (showAsWrong) {
                            Icon(
                                imageVector = Icons.Rounded.Cancel,
                                contentDescription = stringResource(R.string.cd_wrong_icon),
                                tint = extendedColors.wrong,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExplanationAndNextCard(
    isCorrect: Boolean,
    isTimeUp: Boolean,
    pointsEarned: Int,
    speedBonus: Int,
    explanation: String,
    isLastQuestion: Boolean,
    onNextQuestion: () -> Unit
) {
    val extendedColors = CulturaTheme.colors
    val accentColor = if (isCorrect) extendedColors.correct else extendedColors.wrong
    val containerColor = if (isCorrect) extendedColors.correctContainer else MaterialTheme.colorScheme.surfaceContainer

    Surface(
        shape = MaterialTheme.shapes.large,
        color = containerColor,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.6f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("explanation_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = if (isCorrect) extendedColors.correct else extendedColors.goldAccent,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = when {
                        isTimeUp -> stringResource(R.string.time_up_title)
                        isCorrect -> stringResource(R.string.correct_answer_title)
                        else -> stringResource(R.string.wrong_answer_title)
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = accentColor
                )
            }

            if (isCorrect) {
                Text(
                    text = stringResource(R.string.speed_bonus_format, pointsEarned, speedBonus),
                    style = MaterialTheme.typography.labelLarge,
                    color = extendedColors.goldAccent
                )
            }

            Text(
                text = explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Button(
                onClick = onNextQuestion,
                shape = MaterialTheme.shapes.medium,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                contentPadding = PaddingValues(vertical = 14.dp, horizontal = 20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("next_question_button")
            ) {
                Text(
                    text = if (isLastQuestion) {
                        stringResource(R.string.finish_quiz_button)
                    } else {
                        stringResource(R.string.next_question_button)
                    },
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
