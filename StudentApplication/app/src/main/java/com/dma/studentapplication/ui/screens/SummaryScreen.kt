package com.dma.studentapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.ui.theme.BebasFont
import com.dma.studentapplication.viewmodel.AnswerResult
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
            .background(Color(0xFFFFF7F1))
            .padding(top = 46.dp, start = 16.dp, end = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "QUIZ FINISHED!",
            fontFamily = BebasFont,
            fontSize = 28.sp,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "YOU SCORED ${state.score} OUT OF ${state.questions.size}",
            fontFamily = BebasFont,
            fontSize = 18.sp,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.answeredQuestions) { answerResult ->
                AnswerReviewCard(answerResult = answerResult)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                viewModel.resetQuiz()
                onRestart()
            },
            modifier = Modifier
                .width(110.dp)
                .height(36.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF8A6500),
                contentColor = Color.White
            ),
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = "Restart Quiz",
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Composable
fun AnswerReviewCard(
    answerResult: AnswerResult
) {
    val cardColour = if (answerResult.isCorrect) {
        Color(0xFFA8E89B)
    } else {
        Color(0xFFF29B95)
    }

    val question = answerResult.question
    val correctAnswer = question.options[question.correctAnswerIndex]
    val selectedAnswer = question.options[answerResult.selectedAnswerIndex]

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(cardColour, RoundedCornerShape(8.dp))
            .padding(12.dp)
    ) {
        Text(
            text = question.questionText,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Correct Answer: $correctAnswer",
            fontSize = 12.sp
        )

        if (!answerResult.isCorrect) {
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Your Answer: $selectedAnswer",
                fontSize = 12.sp,
                color = Color(0xFFB00020)
            )
        }
    }
}