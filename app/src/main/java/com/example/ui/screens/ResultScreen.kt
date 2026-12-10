package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AnsweredQuestionRecord
import com.example.model.appreciationForScore
import com.example.ui.theme.CulturaTheme
import com.example.viewmodel.QuizUiState

@Composable
fun ResultScreen(
    uiState: QuizUiState,
    onReplay: () -> Unit,
    onReturnHome: () -> Unit
) {
    BackHandler {
        onReturnHome()
    }

    val extendedColors = CulturaTheme.colors
    var animateIn by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        animateIn = true
    }

    val targetPercentage = uiState.successPercentage
    val animatedPercentage by animateIntAsState(
        targetValue = if (animateIn) targetPercentage else 0,
        animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing),
        label = "result_pct"
    )
    val animatedScore by animateIntAsState(
        targetValue = if (animateIn) uiState.currentScore else 0,
        animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing),
        label = "result_score"
    )
    val animatedSweep by animateFloatAsState(
        targetValue = if (animateIn) (targetPercentage / 100f) * 360f else 0f,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "result_sweep"
    )

    val appreciation = appreciationForScore(
        correctCount = uiState.correctCount,
        totalCount = uiState.answeredRecords.size
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, extendedColors.cardBorder),
                tonalElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding(),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier
                            .widthIn(max = 600.dp)
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = onReturnHome,
                            shape = MaterialTheme.shapes.medium,
                            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
                            contentPadding = PaddingValues(vertical = 14.dp, horizontal = 16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .testTag("home_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Home,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = stringResource(R.string.home_button),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        Button(
                            onClick = onReplay,
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            contentPadding = PaddingValues(vertical = 14.dp, horizontal = 16.dp),
                            modifier = Modifier
                                .weight(1.25f)
                                .height(54.dp)
                                .testTag("replay_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = stringResource(R.string.replay_button),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    // Summary Hero Card
                    Surface(
                        shape = MaterialTheme.shapes.extraLarge,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, extendedColors.goldAccent.copy(alpha = 0.5f)),
                        tonalElevation = 6.dp,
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
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = stringResource(R.string.cd_trophy),
                                    tint = extendedColors.goldAccent,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = stringResource(R.string.results_title),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            if (uiState.isNewRecord) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = extendedColors.goldContainer,
                                    border = BorderStroke(1.dp, extendedColors.goldAccent)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            tint = extendedColors.goldAccent,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = stringResource(R.string.new_record_badge),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = extendedColors.goldAccent
                                        )
                                    }
                                }
                            }

                            // Circular Success Rate Gauge + Score
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Box(
                                    modifier = Modifier.size(116.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    val trackColor = MaterialTheme.colorScheme.surfaceVariant
                                    val arcColor = MaterialTheme.colorScheme.primary
                                    val goldColor = extendedColors.goldAccent
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        val strokeWidth = 11.dp.toPx()
                                        drawArc(
                                            color = trackColor,
                                            startAngle = 0f,
                                            sweepAngle = 360f,
                                            useCenter = false,
                                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                                        )
                                        drawArc(
                                            color = if (targetPercentage >= 70) goldColor else arcColor,
                                            startAngle = -90f,
                                            sweepAngle = animatedSweep,
                                            useCenter = false,
                                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                                        )
                                    }
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "$animatedPercentage%",
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.testTag("success_percentage")
                                        )
                                        Text(
                                            text = stringResource(R.string.success_rate_label),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = stringResource(R.string.score_points_format, animatedScore),
                                        style = MaterialTheme.typography.displaySmall,
                                        color = extendedColors.goldAccent,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.testTag("final_score")
                                    )
                                    Text(
                                        text = stringResource(
                                            R.string.correct_count_format,
                                            uiState.correctCount,
                                            uiState.answeredRecords.size
                                        ),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "${uiState.selectedCategory.shortName} • ${uiState.selectedDifficulty.displayName}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }

                            // Appreciation Banner
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = appreciation.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = appreciation.message,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = stringResource(R.string.recap_section_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                itemsIndexed(
                    items = uiState.answeredRecords,
                    key = { index, record -> "${index}_${record.question.id}" }
                ) { index, record ->
                    RecapQuestionCard(
                        number = index + 1,
                        record = record
                    )
                }
            }
        }
    }
}

@Composable
private fun RecapQuestionCard(
    number: Int,
    record: AnsweredQuestionRecord
) {
    val extendedColors = CulturaTheme.colors
    val statusColor = if (record.isCorrect) extendedColors.correct else extendedColors.wrong
    val statusBg = if (record.isCorrect) extendedColors.correctContainer else extendedColors.wrongContainer

    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, statusColor.copy(alpha = 0.35f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("recap_item_${number - 1}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(statusBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (record.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                        contentDescription = if (record.isCorrect) {
                            stringResource(R.string.cd_correct_icon)
                        } else {
                            stringResource(R.string.cd_wrong_icon)
                        },
                        tint = statusColor,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Q$number • ${record.question.category.shortName}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (record.pointsEarned > 0) {
                            Text(
                                text = "+${record.pointsEarned} pts",
                                style = MaterialTheme.typography.labelMedium,
                                color = extendedColors.goldAccent
                            )
                        }
                    }

                    Text(
                        text = record.question.question,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            if (!record.isCorrect) {
                val chosenText = record.selectedIndex?.let { record.question.options.getOrNull(it) }
                Text(
                    text = if (chosenText != null) {
                        stringResource(R.string.your_answer_format, chosenText)
                    } else {
                        stringResource(R.string.your_answer_timeout)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = extendedColors.wrong
                )
            }

            Text(
                text = stringResource(R.string.good_answer_format, record.question.correctAnswerText),
                style = MaterialTheme.typography.bodyMedium,
                color = extendedColors.correct,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = record.question.explanation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
