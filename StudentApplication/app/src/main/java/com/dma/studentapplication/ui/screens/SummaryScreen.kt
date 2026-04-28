package com.dma.studentapplication.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.viewmodel.QuizViewModel

@Composable
fun SummaryScreen(
    viewModel: QuizViewModel,
    onRestart: () -> Unit
) {
    val state = viewModel.uiState.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("QUIZ FINISHED!")

        Spacer(modifier = Modifier.height(16.dp))

        Text("You scored ${state.score} out of ${state.questions.size}")

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.resetQuiz()
                onRestart()
            }
        ) {
            Text("Restart Quiz")
        }
    }
}