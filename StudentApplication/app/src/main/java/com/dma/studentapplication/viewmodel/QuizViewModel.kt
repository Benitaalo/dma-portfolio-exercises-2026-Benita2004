package com.dma.studentapplication.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dma.studentapplication.data.local.DatabaseProvider
import com.dma.studentapplication.data.local.QuizAnswerEntity
import com.dma.studentapplication.data.local.QuizHistoryEntity
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.repository.QuizHistoryRepository
import com.dma.studentapplication.repository.QuizRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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

class QuizViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = QuizRepository()

    private val dao =
        DatabaseProvider
            .getDatabase(application)
            .quizHistoryDao()

    private val historyRepository =
        QuizHistoryRepository(dao)

    val quizHistory = historyRepository
        .getAllQuizHistory()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _uiState = MutableStateFlow(QuizUiState())

    val uiState: StateFlow<QuizUiState> =
        _uiState.asStateFlow()

    private var quizResultSaved = false

    fun startQuiz(
        context: Context,
        topicName: String,
        fileName: String
    ) {
        quizResultSaved = false

        val loadedQuestions =
            repository.loadQuestions(context, fileName)
                .questions
                .shuffled()
                .take(10)

        _uiState.value = QuizUiState(
            topicName = topicName,
            questions = loadedQuestions
        )
    }

    fun submitAnswer(
        selectedAnswerIndex: Int
    ) {
        val currentState = _uiState.value

        val currentQuestion =
            currentState.questions[currentState.currentQuestionIndex]

        val isCorrect =
            selectedAnswerIndex == currentQuestion.correctAnswerIndex

        val answerResult = AnswerResult(
            question = currentQuestion,
            selectedAnswerIndex = selectedAnswerIndex,
            isCorrect = isCorrect
        )

        val updatedAnswers =
            currentState.answeredQuestions + answerResult

        val newScore =
            if (isCorrect) {
                currentState.score + 1
            } else {
                currentState.score
            }

        val nextIndex =
            currentState.currentQuestionIndex + 1

        val finished =
            nextIndex >= currentState.questions.size

        _uiState.value = currentState.copy(
            score = newScore,
            currentQuestionIndex =
                if (finished) {
                    currentState.currentQuestionIndex
                } else {
                    nextIndex
                },
            quizFinished = finished,
            answeredQuestions = updatedAnswers
        )
    }

    fun saveQuizResult() {
        val currentState = _uiState.value

        if (quizResultSaved) {
            return
        }

        if (
            currentState.questions.isEmpty() ||
            currentState.answeredQuestions.isEmpty() ||
            !currentState.quizFinished
        ) {
            return
        }

        quizResultSaved = true

        viewModelScope.launch {
            val quizHistory = QuizHistoryEntity(
                topic = currentState.topicName,
                score = currentState.score,
                totalQuestions = currentState.questions.size,
                date = SimpleDateFormat(
                    "dd MMM yyyy, HH:mm",
                    Locale.getDefault()
                ).format(Date())
            )

            val quizHistoryId =
                historyRepository.insertQuizResult(quizHistory).toInt()

            val savedAnswers =
                currentState.answeredQuestions.map { answerResult ->
                    val question = answerResult.question

                    QuizAnswerEntity(
                        quizHistoryId = quizHistoryId,
                        questionText = question.questionText,
                        correctAnswer = question.options[question.correctAnswerIndex],
                        selectedAnswer = question.options[answerResult.selectedAnswerIndex],
                        isCorrect = answerResult.isCorrect
                    )
                }

            historyRepository.insertQuizAnswers(savedAnswers)
        }
    }

    fun getAnswersForQuiz(
        quizHistoryId: Int
    ) = historyRepository.getAnswersForQuiz(quizHistoryId)

    fun resetQuiz() {
        quizResultSaved = false
        _uiState.value = QuizUiState()
    }
}