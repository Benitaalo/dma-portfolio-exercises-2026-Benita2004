package com.dma.studentapplication.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.ui.theme.BebasFont
import com.dma.studentapplication.viewmodel.QuizViewModel

@Composable
fun TopicScreen(
    context: Context,
    viewModel: QuizViewModel,
    onTopicSelected: () -> Unit,
    onHistoryClicked: () -> Unit
) {

    val topics = listOf(
        "Activity & Intent" to "activity_&_intent.json",
        "Jetpack Compose" to "jetpack_compose.json",
        "Kotlin" to "kotlin.json",
        "ViewModel & Room" to "viewmodel_&_room.json"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF7F1))
            .padding(top = 48.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "ANDROID TOPICS",
            fontFamily = BebasFont,
            fontSize = 36.sp,
            letterSpacing = 2.5.sp,
            color = Color(0xFF211A17)
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),

            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 20.dp)
        ) {

            items(topics) { (name, file) ->

                Button(
                    onClick = {
                        viewModel.startQuiz(
                            context,
                            name,
                            file
                        )

                        onTopicSelected()
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp),

                    shape = RoundedCornerShape(10.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF8A6500),
                        contentColor = Color.White
                    ),

                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.Start
                    ) {

                        Text(
                            text = name,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        // History Button
        Button(
            onClick = {
                onHistoryClicked()
            },

            modifier = Modifier
                .padding(bottom = 24.dp)
                .width(180.dp)
                .height(42.dp),

            shape = RoundedCornerShape(20.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF8A6500),
                contentColor = Color.White
            )
        ) {

            Text(
                text = "Quiz History",
                fontSize = 14.sp
            )
        }
    }
}