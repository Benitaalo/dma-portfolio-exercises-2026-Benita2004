package com.dma.studentapplication.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.repository.QuizRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.text.compareTo

data class QuizUiState(
    val topicName: String = "",
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val quizFinished: Boolean = false
)

class QuizViewModel : ViewModel() {

    private val repository = QuizRepository()

    /*
     * MutableStateFlow stores the current quiz state.
     * It is private so only the ViewModel can change it.
     */
    private val _uiState = MutableStateFlow(QuizUiState())

    /*
     * The UI observes this public StateFlow.
     * This keeps the UI reactive but prevents it from directly changing the data.
     */
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    /*
     * This starts a quiz by loading the selected topic's JSON file.
     * The questions are shuffled and limited to 10 because the brief requires
     * each quiz to be 10 questions long.
     */
    fun startQuiz(context: Context, topicName: String, fileName: String) {
        val loadedQuestions = repository.loadQuestions(context, fileName).questions
            .shuffled()
            .take(10)

        _uiState.value = QuizUiState(
            topicName = topicName,
            questions = loadedQuestions
        )
    }

    /*
     * This checks the selected answer, updates the score,
     * and moves to the next question.
     */
    fun submitAnswer(selectedAnswerIndex: Int) {
        val currentState = _uiState.value
        val currentQuestion = currentState.questions[currentState.currentQuestionIndex]

        val newScore =
            if (selectedAnswerIndex == currentQuestion.correctAnswerIndex) {
                currentState.score + 1
            } else {
                currentState.score
            }

        val nextIndex = currentState.currentQuestionIndex + 1
        val finished = nextIndex.compareTo(currentState.questions.size)

        _uiState.value = currentState.copy(
            score = newScore,
            currentQuestionIndex = if (finished) currentState.currentQuestionIndex else nextIndex,
            quizFinished = finished
        )
    }

    /*
     * This resets the quiz back to the initial state.
     * It will be used when the user presses Restart Quiz.
     */
    fun resetQuiz() {
        _uiState.value = QuizUiState()
    }
}