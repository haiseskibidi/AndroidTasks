package ru.fefu.androidtasks.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.fefu.androidtasks.data.QuizData

enum class QuizScreenState {
    WELCOME, QUESTION, RESULT
}

data class QuizUiState(
    val screenState: QuizScreenState = QuizScreenState.WELCOME,
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val isAnswerConfirmed: Boolean = false
)

class QuizViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private val questions = QuizData.questions

    fun startQuiz() {
        _uiState.update {
            it.copy(
                screenState = QuizScreenState.QUESTION,
                currentQuestionIndex = 0,
                score = 0,
                selectedAnswerIndex = null,
                isAnswerConfirmed = false
            )
        }
    }

    fun selectAnswer(index: Int) {
        if (_uiState.value.isAnswerConfirmed) return
        _uiState.update { it.copy(selectedAnswerIndex = index) }
    }

    fun confirmAnswer() {
        val currentState = _uiState.value
        if (currentState.selectedAnswerIndex == null || currentState.isAnswerConfirmed) return

        val currentQuestion = questions[currentState.currentQuestionIndex]
        val isCorrect = currentState.selectedAnswerIndex == currentQuestion.correctAnswerIndex
        
        _uiState.update {
            it.copy(
                isAnswerConfirmed = true,
                score = if (isCorrect) it.score + 1 else it.score
            )
        }
    }

    fun nextQuestion() {
        val currentState = _uiState.value
        if (currentState.currentQuestionIndex < questions.lastIndex) {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = it.currentQuestionIndex + 1,
                    selectedAnswerIndex = null,
                    isAnswerConfirmed = false
                )
            }
        } else {
            _uiState.update {
                it.copy(screenState = QuizScreenState.RESULT)
            }
        }
    }
    
    fun restartQuiz() {
        startQuiz()
    }
}
