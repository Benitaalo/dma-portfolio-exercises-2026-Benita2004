package com.dma.studentapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.data.local.QuizHistoryEntity
import com.dma.studentapplication.viewmodel.QuizViewModel

@Composable
fun HistoryScreen(
    viewModel: QuizViewModel,
    onHistoryClicked: (Int) -> Unit,
    onBackClicked: () -> Unit
) {

    val historyList = viewModel.quizHistory.collectAsState().value

    var expanded by remember { mutableStateOf(false) }
    var selectedFilter by remember { mutableStateOf("All") }

    val filteredList = when (selectedFilter) {
        "All" -> historyList
        else -> historyList.filter { it.topic == selectedFilter }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7F1))
            .padding(horizontal = 14.dp, vertical = 18.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black,
                    modifier = Modifier
                        .size(20.dp)
                        .clickable {
                            onBackClicked()
                        }
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "QUIZ HISTORY",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Box {

                IconButton(
                    onClick = { expanded = true },
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.FilterList,
                        contentDescription = "Filter",
                        tint = Color.Black
                    )
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier
                        .background(
                            color = Color(0xFFF1E8DC),
                            shape = RoundedCornerShape(8.dp)
                        )
                ) {

                    val filterOptions =
                        listOf("All") + historyList.map { it.topic }.distinct()

                    filterOptions.forEach { option ->

                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = option,
                                    fontSize = 14.sp,
                                    color = Color.Black
                                )
                            },
                            onClick = {
                                selectedFilter = option
                                expanded = false
                            },
                            contentPadding = PaddingValues(
                                horizontal = 14.dp,
                                vertical = 4.dp
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            items(filteredList) { history ->

                HistoryCard(
                    history = history,
                    onClick = {
                        onHistoryClicked(history.id)
                    }
                )
            }
        }
    }
}

@Composable
fun HistoryCard(
    history: QuizHistoryEntity,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .background(
                Color(0xFFE8DDCF),
                RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {

        Text(
            text = history.topic.uppercase(),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = history.date,
            fontSize = 15.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "SCORE: ${history.score}/${history.totalQuestions}",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5B4300)
        )
    }
}