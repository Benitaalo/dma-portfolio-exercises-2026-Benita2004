package com.dma.studentapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.data.local.QuizAnswerEntity
import com.dma.studentapplication.viewmodel.QuizViewModel

@Composable
fun HistoryDetailScreen(
    viewModel: QuizViewModel,
    historyId: Int,
    onBackClicked: () -> Unit
) {
    val answers = viewModel
        .getAnswersForQuiz(historyId)
        .collectAsState(initial = emptyList())
        .value

    val historyList = viewModel.quizHistory.collectAsState().value

    val selectedHistory = historyList.find { it.id == historyId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7F1))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFFF7F1))
                .padding(top = 34.dp, start = 10.dp, end = 10.dp, bottom = 12.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.Black,
                modifier = Modifier
                    .size(22.dp)
                    .clickable {
                        onBackClicked()
                    }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${selectedHistory?.topic?.uppercase() ?: "QUIZ"} - ${selectedHistory?.score ?: 0}/${selectedHistory?.totalQuestions ?: answers.size}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Default,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = selectedHistory?.date ?: "",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Default,
                color = Color.Black
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(answers) { answer ->
                HistoryAnswerCard(answer = answer)
            }
        }
    }
}

@Composable
fun HistoryAnswerCard(
    answer: QuizAnswerEntity
) {
    val cardColour =
        if (answer.isCorrect) {
            Color(0xFFB8EBAA)
        } else {
            Color(0xFFF2B0AA)
        }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = cardColour,
                shape = RoundedCornerShape(10.dp)
            )
            .padding(12.dp)
    ) {
        Text(
            text = answer.questionText,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.Default,
            color = Color.Black,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Correct: ${answer.correctAnswer}",
            fontSize = 13.sp,
            fontFamily = FontFamily.Default,
            color = Color.Black,
            lineHeight = 18.sp
        )

        if (!answer.isCorrect) {
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Your Answer: ${answer.selectedAnswer}",
                fontSize = 13.sp,
                fontFamily = FontFamily.Default,
                color = Color(0xFFB00020),
                lineHeight = 18.sp
            )
        }
    }
}