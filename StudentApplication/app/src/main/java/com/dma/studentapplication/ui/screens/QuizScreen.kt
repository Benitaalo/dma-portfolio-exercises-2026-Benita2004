package com.dma.studentapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.viewmodel.QuizViewModel
import com.dma.studentapplication.ui.theme.BebasFont

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onQuizFinished: () -> Unit
) {

    val state = viewModel.uiState.collectAsState().value

    if (state.quizFinished) {
        onQuizFinished()
        return
    }

    val currentQuestion = state.questions[state.currentQuestionIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {

        Text(
            text = "Question ${state.currentQuestionIndex + 1}",
            fontFamily = BebasFont,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = currentQuestion.questionText.uppercase(),
            fontFamily = BebasFont,
            fontSize = 22.sp,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        currentQuestion.options.forEachIndexed { index, option ->

            Button(
                onClick = {
                    viewModel.submitAnswer(index)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Text("${index + 1}. $option")
            }
        }
    }
}