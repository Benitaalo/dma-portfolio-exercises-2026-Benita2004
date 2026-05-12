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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.viewmodel.AnswerResult
import com.dma.studentapplication.viewmodel.QuizViewModel

@Composable
fun SummaryScreen(
    viewModel: QuizViewModel,
    onRestart: () -> Unit
) {

    val state = viewModel.uiState.collectAsState().value

    // Save quiz result when summary screen opens
    LaunchedEffect(Unit) {
        viewModel.saveQuizResult()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7F1))
            .padding(top = 46.dp, start = 16.dp, end = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Title
        Text(
            text = "Quiz Finished!",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Score
        Text(
            text = "You scored ${state.score} out of ${state.questions.size}",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF2B2B2B)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Answer Review Cards
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            items(state.answeredQuestions) { answerResult ->

                AnswerReviewCard(
                    answerResult = answerResult
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Restart Button
        Button(
            onClick = {
                viewModel.resetQuiz()
                onRestart()
            },

            modifier = Modifier
                .width(140.dp)
                .height(44.dp),

            shape = RoundedCornerShape(22.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF8A6500),
                contentColor = Color.White
            )
        ) {

            Text(
                text = "Restart Quiz",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Composable
fun AnswerReviewCard(
    answerResult: AnswerResult
) {

    // Green for correct answers
    // Red for incorrect answers
    val cardColour = if (answerResult.isCorrect) {
        Color(0xFFA8E89B)
    } else {
        Color(0xFFF29B95)
    }

    val question = answerResult.question

    val correctAnswer =
        question.options[question.correctAnswerIndex]

    val selectedAnswer =
        question.options[answerResult.selectedAnswerIndex]

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = cardColour,
                shape = RoundedCornerShape(14.dp)
            )
            .padding(14.dp)
    ) {

        // Question text
        Text(
            text = question.questionText,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 22.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Correct answer
        Text(
            text = "Correct Answer: $correctAnswer",
            fontSize = 14.sp,
            lineHeight = 20.sp,
            color = Color(0xFF1E1E1E)
        )

        // User answer if incorrect
        if (!answerResult.isCorrect) {

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Your Answer: $selectedAnswer",
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = Color(0xFF8B0000),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}