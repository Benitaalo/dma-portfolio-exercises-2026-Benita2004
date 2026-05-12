package com.dma.studentapplication.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_answers")
data class QuizAnswerEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val quizHistoryId: Int,

    val questionText: String,

    val correctAnswer: String,

    val selectedAnswer: String,

    val isCorrect: Boolean
)

