package com.dma.studentapplication.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_history")
data class QuizHistoryEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val topic: String,

    val score: Int,

    val totalQuestions: Int,

    val date: String
)