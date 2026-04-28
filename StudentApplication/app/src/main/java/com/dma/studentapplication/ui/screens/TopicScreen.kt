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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.viewmodel.QuizViewModel
import com.dma.studentapplication.ui.theme.BebasFont

@Composable
fun TopicScreen(
    context: Context,
    viewModel: QuizViewModel,
    onTopicSelected: () -> Unit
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
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "ANDROID TOPICS",
            fontFamily = BebasFont,
            fontSize = 28.sp,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(topics) { (name, file) ->

                Button(
                    onClick = {
                        viewModel.startQuiz(context, name, file)
                        onTopicSelected()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF8A6500),
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = name,
                        fontFamily = BebasFont,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}