package com.dma.studentapplication.repository

import com.dma.studentapplication.data.local.QuizAnswerEntity
import com.dma.studentapplication.data.local.QuizHistoryDao
import com.dma.studentapplication.data.local.QuizHistoryEntity

class QuizHistoryRepository(
    private val dao: QuizHistoryDao
) {

    suspend fun insertQuizResult(
        quizHistory: QuizHistoryEntity
    ): Long {
        return dao.insertQuizResult(quizHistory)
    }

    suspend fun insertQuizAnswers(
        answers: List<QuizAnswerEntity>
    ) {
        dao.insertQuizAnswers(answers)
    }

    fun getAllQuizHistory() =
        dao.getAllQuizHistory()

    fun getQuizHistoryByTopic(topic: String) =
        dao.getQuizHistoryByTopic(topic)

    fun getAllTopics() =
        dao.getAllTopics()

    fun getAnswersForQuiz(quizHistoryId: Int) =
        dao.getAnswersForQuiz(quizHistoryId)
}