package com.dma.studentapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.data.local.QuizHistoryEntity
import com.dma.studentapplication.viewmodel.QuizViewModel

@Composable
fun HistoryScreen(
    viewModel: QuizViewModel
) {
    val historyList = viewModel.quizHistory.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7F1))
            .padding(top = 48.dp, start = 16.dp, end = 16.dp)
    ) {
        Text(
            text = "Quiz History",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (historyList.isEmpty()) {
            Text(
                text = "No quiz history yet.",
                fontSize = 16.sp,
                color = Color.DarkGray
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(historyList) { history ->
                    HistoryCard(history = history)
                }
            }
        }
    }
}

@Composable
fun HistoryCard(
    history: QuizHistoryEntity
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFE8DDCF), RoundedCornerShape(12.dp))
            .padding(14.dp)
    ) {
        Text(
            text = history.topic,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = history.date,
            fontSize = 13.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Score: ${history.score}/${history.totalQuestions}",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF4A3500)
        )
    }
}

