package com.dma.studentapplication.data.local

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    private var INSTANCE: QuizDatabase? = null

    fun getDatabase(context: Context): QuizDatabase {

        return INSTANCE ?: synchronized(this) {

            val instance = Room.databaseBuilder(
                context.applicationContext,
                QuizDatabase::class.java,
                "quiz_database"
            )
                .fallbackToDestructiveMigration()
                .build()

            INSTANCE = instance

            instance
        }
    }
}