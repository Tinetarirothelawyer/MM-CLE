package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.QuizQuestion
import com.example.data.repository.TrainingDataProvider
import com.example.ui.theme.*
import com.example.ui.viewmodel.TrainingUiState
import com.example.ui.viewmodel.TrainingViewModel

@Composable
fun CleQuizScreen(
    uiState: TrainingUiState,
    viewModel: TrainingViewModel,
    modifier: Modifier = Modifier
) {
    val questions = TrainingDataProvider.cleQuizQuestions

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "CLE Knowledge Assessment",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "10 Practical Statutory Questions • SI 120, 122, 128 & 129",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    if (uiState.isQuizSubmitted) {
                        Surface(
                            color = if (uiState.quizScore >= 7) EmeraldContainer else ErrorRed.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                "Score: ${uiState.quizScore} / ${questions.size}",
                                color = if (uiState.quizScore >= 7) OnEmeraldContainer else ErrorRed,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        // Quiz Questions List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 10.dp)
        ) {
            // Certificate/Result Banner if submitted
            if (uiState.isQuizSubmitted) {
                item {
                    QuizResultSummaryCard(
                        score = uiState.quizScore,
                        total = questions.size,
                        onReset = { viewModel.resetQuiz() }
                    )
                }
            }

            itemsIndexed(questions) { qIdx, question ->
                QuizQuestionItemCard(
                    questionIndex = qIdx,
                    question = question,
                    selectedOptionIndex = uiState.selectedAnswers[qIdx],
                    isSubmitted = uiState.isQuizSubmitted,
                    onSelectOption = { optIdx -> viewModel.selectQuizAnswer(qIdx, optIdx) }
                )
            }

            // Submit Button
            item {
                if (!uiState.isQuizSubmitted) {
                    val answeredCount = uiState.selectedAnswers.size
                    Button(
                        onClick = { viewModel.submitQuiz() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("submit_quiz_button"),
                        shape = RoundedCornerShape(12.dp),
                        enabled = answeredCount > 0
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Submit Answers ($answeredCount / ${questions.size})",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    OutlinedButton(
                        onClick = { viewModel.resetQuiz() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("retake_quiz_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Retake Assessment", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun QuizQuestionItemCard(
    questionIndex: Int,
    question: QuizQuestion,
    selectedOptionIndex: Int?,
    isSubmitted: Boolean,
    onSelectOption: (Int) -> Unit
) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val surfaceColor = MaterialTheme.colorScheme.surface
    val surfaceVariantColor = MaterialTheme.colorScheme.surfaceVariant
    val outlineVariantColor = MaterialTheme.colorScheme.outlineVariant

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("quiz_question_${questionIndex + 1}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Question Header & SI Reference Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        "Question ${questionIndex + 1}",
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        question.statutoryReference,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                question.question,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Options
            question.options.forEachIndexed { optIdx, optionText ->
                val isSelected = selectedOptionIndex == optIdx
                val isCorrect = optIdx == question.correctIndex

                val containerColor = when {
                    !isSubmitted && isSelected -> primaryColor.copy(alpha = 0.12f)
                    isSubmitted && isCorrect -> EmeraldAccent.copy(alpha = 0.15f)
                    isSubmitted && isSelected && !isCorrect -> ErrorRed.copy(alpha = 0.15f)
                    else -> surfaceVariantColor.copy(alpha = 0.4f)
                }

                val borderColor = when {
                    !isSubmitted && isSelected -> primaryColor
                    isSubmitted && isCorrect -> EmeraldAccent
                    isSubmitted && isSelected && !isCorrect -> ErrorRed
                    else -> outlineVariantColor
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(enabled = !isSubmitted) { onSelectOption(optIdx) },
                    color = containerColor,
                    shape = RoundedCornerShape(8.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val optionLetter = ('A' + optIdx).toString()
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isSelected || (isSubmitted && isCorrect)) primaryColor else surfaceColor
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                optionLetter,
                                color = if (isSelected || (isSubmitted && isCorrect)) Color.White else MaterialTheme.colorScheme.onSurface,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            optionText,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f),
                            lineHeight = 16.sp
                        )

                        if (isSubmitted) {
                            if (isCorrect) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "Correct", tint = EmeraldAccent, modifier = Modifier.size(18.dp))
                            } else if (isSelected) {
                                Icon(Icons.Default.Cancel, contentDescription = "Incorrect", tint = ErrorRed, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }

            // Detailed Statutory Explanation if submitted
            if (isSubmitted) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Statutory Explanation & Legal Basis", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            question.explanation,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun QuizResultSummaryCard(score: Int, total: Int, onReset: () -> Unit) {
    val passed = score >= 7
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (passed) EmeraldContainer else ErrorRed.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(14.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, if (passed) EmeraldAccent else ErrorRed)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                if (passed) Icons.Default.Verified else Icons.Default.Warning,
                contentDescription = null,
                tint = if (passed) EmeraldAccent else ErrorRed,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                if (passed) "CLE Competency Certified!" else "Review Regulations & Retake",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = if (passed) OnEmeraldContainer else ErrorRed
            )
            Text(
                "You answered $score out of $total questions correctly (${(score * 100) / total}%).",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                if (passed)
                    "You demonstrated mastery over SI 120, SI 122, SI 128, and SI 129 of 2026 for commercial and legal practice."
                else
                    "Please review the detailed explanations below to master the specific statutory thresholds, warranties, and penalties.",
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
