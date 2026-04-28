package com.dma.studentapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dma.studentapplication.ui.theme.StudentApplicationTheme
import com.dma.studentapplication.ui.screens.TopicScreen
import com.dma.studentapplication.viewmodel.QuizViewModel
import com.dma.studentapplication.ui.screens.QuizScreen
import com.dma.studentapplication.ui.screens.SummaryScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentApplicationTheme(dynamicColor = false) {
                StudentApplication()
            }
        }
    }
}


@Composable
fun StudentApplication() {

    val viewModel = androidx.compose.runtime.remember {
        QuizViewModel()
    }

    val startQuiz = androidx.compose.runtime.remember {
        androidx.compose.runtime.mutableStateOf(false)
    }

    val showSummary = androidx.compose.runtime.remember {
        androidx.compose.runtime.mutableStateOf(false)
    }

    if (!startQuiz.value) {

        TopicScreen(
            context = androidx.compose.ui.platform.LocalContext.current,
            viewModel = viewModel,
            onTopicSelected = {
                startQuiz.value = true
                showSummary.value = false
            }
        )

    } else if (showSummary.value) {

        SummaryScreen(
            viewModel = viewModel,
            onRestart = {
                startQuiz.value = false
                showSummary.value = false
            }
        )

    } else {

        QuizScreen(
            viewModel = viewModel,
            onQuizFinished = {
                showSummary.value = true
            }
        )
    }
}
@Preview(showBackground = true,
    showSystemUi = true)
@Composable
fun StudentApplicationPreview() {
    StudentApplicationTheme {
        StudentApplication()
    }
}
