package com.dma.studentapplication.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizHistoryDao {

    @Insert
    suspend fun insertQuizResult(quizHistory: QuizHistoryEntity): Long

    @Insert
    suspend fun insertQuizAnswers(answers: List<QuizAnswerEntity>)

    @Query("SELECT * FROM quiz_history ORDER BY id DESC")
    fun getAllQuizHistory(): Flow<List<QuizHistoryEntity>>

    @Query("SELECT * FROM quiz_history WHERE topic = :topic ORDER BY id DESC")
    fun getQuizHistoryByTopic(topic: String): Flow<List<QuizHistoryEntity>>

    @Query("SELECT DISTINCT topic FROM quiz_history ORDER BY topic ASC")
    fun getAllTopics(): Flow<List<String>>

    @Query("SELECT * FROM quiz_answers WHERE quizHistoryId = :quizHistoryId")
    fun getAnswersForQuiz(quizHistoryId: Int): Flow<List<QuizAnswerEntity>>
}