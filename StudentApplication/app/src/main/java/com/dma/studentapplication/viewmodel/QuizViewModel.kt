package com.dma.studentapplication.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.repository.QuizRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AnswerResult(
    val question: Question,
    val selectedAnswerIndex: Int,
    val isCorrect: Boolean
)

data class QuizUiState(
    val topicName: String = "",
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val quizFinished: Boolean = false,
    val answeredQuestions: List<AnswerResult> = emptyList()
)

class QuizViewModel : ViewModel() {

    private val repository = QuizRepository()

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun startQuiz(context: Context, topicName: String, fileName: String) {
        val loadedQuestions = repository.loadQuestions(context, fileName).questions
            .shuffled()
            .take(10)

        _uiState.value = QuizUiState(
            topicName = topicName,
            questions = loadedQuestions
        )
    }

    fun submitAnswer(selectedAnswerIndex: Int) {
        val currentState = _uiState.value
        val currentQuestion = currentState.questions[currentState.currentQuestionIndex]

        val isCorrect = selectedAnswerIndex == currentQuestion.correctAnswerIndex

        val answerResult = AnswerResult(
            question = currentQuestion,
            selectedAnswerIndex = selectedAnswerIndex,
            isCorrect = isCorrect
        )

        val updatedAnswers = currentState.answeredQuestions + answerResult

        val newScore = if (isCorrect) {
            currentState.score + 1
        } else {
            currentState.score
        }

        val nextIndex = currentState.currentQuestionIndex + 1
        val finished = nextIndex >= currentState.questions.size

        _uiState.value = currentState.copy(
            score = newScore,
            currentQuestionIndex = if (finished) currentState.currentQuestionIndex else nextIndex,
            quizFinished = finished,
            answeredQuestions = updatedAnswers
        )
    }

    fun resetQuiz() {
        _uiState.value = QuizUiState()
    }
}