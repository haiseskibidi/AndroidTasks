package ru.fefu.androidtasks.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.fefu.androidtasks.R
import ru.fefu.androidtasks.data.QuizData

@Composable
fun QuizApp(viewModel: QuizViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    when (uiState.screenState) {
        QuizScreenState.WELCOME -> WelcomeScreen(onStartClick = { viewModel.startQuiz() })
        QuizScreenState.QUESTION -> {
            val question = QuizData.questions[uiState.currentQuestionIndex]
            QuestionScreen(
                questionIndex = uiState.currentQuestionIndex,
                totalQuestions = QuizData.questions.size,
                questionText = question.text,
                options = question.options,
                selectedOptionIndex = uiState.selectedAnswerIndex,
                isAnswerConfirmed = uiState.isAnswerConfirmed,
                correctAnswerIndex = if (uiState.isAnswerConfirmed) question.correctAnswerIndex else null,
                onOptionSelected = { viewModel.selectAnswer(it) },
                onNextClick = {
                    if (uiState.isAnswerConfirmed) {
                        viewModel.nextQuestion()
                    } else {
                        viewModel.confirmAnswer()
                    }
                }
            )
        }
        QuizScreenState.RESULT -> ResultScreen(
            score = uiState.score,
            totalQuestions = QuizData.questions.size,
            onRestartClick = { viewModel.restartQuiz() }
        )
    }
}

@Composable
fun WelcomeScreen(onStartClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.quiz_logo),
            contentDescription = "Logo",
            modifier = Modifier.size(300.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Otaku Quiz",
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Проверка на знание аниме-культуры. Классика и база.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onStartClick) {
            Text("Начать")
        }
    }
}

@Composable
fun QuestionScreen(
    questionIndex: Int,
    totalQuestions: Int,
    questionText: String,
    options: List<String>,
    selectedOptionIndex: Int?,
    isAnswerConfirmed: Boolean,
    correctAnswerIndex: Int?,
    onOptionSelected: (Int) -> Unit,
    onNextClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Вопрос ${questionIndex + 1} из $totalQuestions",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = questionText,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(24.dp))
        
        options.forEachIndexed { index, option ->
            val isSelected = selectedOptionIndex == index
            val isCorrect = index == correctAnswerIndex
            val isError = isAnswerConfirmed && isSelected && index != correctAnswerIndex
            
            val cardColors = if (isAnswerConfirmed) {
                if (index == correctAnswerIndex) {
                    CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                } else if (isSelected) {
                    CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                } else {
                    CardDefaults.cardColors()
                }
            } else {
                if (isSelected) {
                     CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                } else {
                    CardDefaults.cardColors()
                }
            }

            Card(
                colors = cardColors,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .selectable(
                        selected = isSelected,
                        onClick = { if (!isAnswerConfirmed) onOptionSelected(index) }
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = isSelected,
                        onClick = null
                    )
                    Text(
                        text = option,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onNextClick,
            enabled = selectedOptionIndex != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isAnswerConfirmed) "Дальше" else "Ответить")
        }
    }
}

@Composable
fun ResultScreen(
    score: Int,
    totalQuestions: Int,
    onRestartClick: () -> Unit
) {
    val percentage = (score.toFloat() / totalQuestions.toFloat()) * 100
    val comment = when {
        percentage < 50 -> "Ты пока ещё Генин. Смотри больше!"
        percentage < 80 -> "Человек высокой культуры."
        else -> "Твой уровень IT'S OVER 9000!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Результат",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "$score из $totalQuestions",
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "${percentage.toInt()}%",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = comment,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onRestartClick) {
            Text("Пройти ещё раз")
        }
    }
}
