package com.dma.studentapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.viewmodel.QuizViewModel

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onQuizFinished: () -> Unit
) {

    val state = viewModel.uiState.collectAsState().value

    // If quiz is finished, go to next screen
    if (state.quizFinished) {
        onQuizFinished()
        return
    }

    val currentQuestion = state.questions[state.currentQuestionIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Question ${state.currentQuestionIndex + 1}")

        Spacer(modifier = Modifier.height(16.dp))

        Text(currentQuestion.questionText)

        Spacer(modifier = Modifier.height(20.dp))

        // Show answer options
        currentQuestion.options.forEachIndexed { index, option ->

            Button(
                onClick = {
                    viewModel.submitAnswer(index)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Text(option)
            }
        }
    }
}