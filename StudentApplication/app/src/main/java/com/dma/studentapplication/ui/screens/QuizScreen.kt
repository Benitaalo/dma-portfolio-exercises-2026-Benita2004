package com.dma.studentapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.ui.theme.BebasFont
import com.dma.studentapplication.viewmodel.QuizViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onQuizFinished: () -> Unit
) {
    val state = viewModel.uiState.collectAsState().value
    val scope = rememberCoroutineScope()

    if (state.quizFinished) {
        onQuizFinished()
        return
    }

    val currentQuestion = state.questions[state.currentQuestionIndex]
    var selectedIndex by remember(state.currentQuestionIndex) { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7F1))
            .padding(top = 48.dp, start = 20.dp, end = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE8DDCF), RoundedCornerShape(10.dp))
                .padding(12.dp)
        ) {
            Text(
                text = "Question ${state.currentQuestionIndex + 1}:",
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = currentQuestion.questionText.uppercase(),
                fontFamily = BebasFont,
                fontSize = 22.sp,
                letterSpacing = 1.sp,
                lineHeight = 30.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Divider(color = Color(0xFFD2C7B8))

            Spacer(modifier = Modifier.height(10.dp))

            currentQuestion.options.forEachIndexed { index, option ->
                val isSelected = selectedIndex == index

                Button(
                    onClick = {
                        if (selectedIndex == null) {
                            selectedIndex = index
                            scope.launch {
                                delay(1250)
                                viewModel.submitAnswer(index)
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) Color(0xFF8A6500) else Color(0xFFEFE3CF),
                        contentColor = if (isSelected) Color.White else Color.Black
                    ),
                    contentPadding = PaddingValues(horizontal = 14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "${'A' + index}. $option",
                            fontSize = 14.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}