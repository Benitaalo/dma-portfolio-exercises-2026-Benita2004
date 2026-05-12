package com.dma.studentapplication.repository

import com.dma.studentapplication.data.local.QuizHistoryDao
import com.dma.studentapplication.data.local.QuizHistoryEntity

class QuizHistoryRepository(
    private val dao: QuizHistoryDao
) {

    suspend fun insertQuizResult(
        quizHistory: QuizHistoryEntity
    ) {
        dao.insertQuizResult(quizHistory)
    }

    fun getAllQuizHistory() =
        dao.getAllQuizHistory()

    fun getQuizHistoryByTopic(topic: String) =
        dao.getQuizHistoryByTopic(topic)

    fun getAllTopics() =
        dao.getAllTopics()
}