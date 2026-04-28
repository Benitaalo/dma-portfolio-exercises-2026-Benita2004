package com.dma.studentapplication.repository

import android.content.Context
import com.dma.studentapplication.model.QuestionList
import kotlinx.serialization.json.Json

class QuizRepository {

    /*
     * This function loads quiz questions from a JSON file in the assets folder.
     * I created this inside a Repository so that data handling is separated
     * from the UI and ViewModel (following MVVM structure).
     */
    fun loadQuestions(context: Context, fileName: String): QuestionList {

        // Open the JSON file from the assets folder
        val jsonText = context.assets.open(fileName)
            .bufferedReader()
            .use { it.readText() }

        /*
         * Convert JSON text into Kotlin objects using serialization.
         * This matches the QuestionList data class structure.
         */
        return Json.decodeFromString<QuestionList>(jsonText)
    }
}