package com.dma.studentapplication.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [QuizHistoryEntity::class],
    version = 1
)

abstract class QuizDatabase : RoomDatabase() {

    abstract fun quizHistoryDao(): QuizHistoryDao
}