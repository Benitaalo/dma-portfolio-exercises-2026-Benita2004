package com.dma.studentapplication

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.dma.studentapplication.ui.screens.HistoryScreen
import com.dma.studentapplication.ui.screens.QuizScreen
import com.dma.studentapplication.ui.screens.SummaryScreen
import com.dma.studentapplication.ui.screens.TopicScreen
import com.dma.studentapplication.ui.theme.StudentApplicationTheme
import com.dma.studentapplication.viewmodel.QuizViewModel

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

    val context = LocalContext.current

    val viewModel = remember {
        QuizViewModel(
            application = context.applicationContext as Application
        )
    }

    val startQuiz = remember {
        mutableStateOf(false)
    }

    val showSummary = remember {
        mutableStateOf(false)
    }

    val showHistory = remember {
        mutableStateOf(false)
    }

    val selectedHistoryId = remember {
        mutableStateOf<Int?>(null)
    }

    when {

        // Show history screen
        showHistory.value -> {

            HistoryScreen(
                viewModel = viewModel,

                onHistoryClicked = { historyId ->
                    selectedHistoryId.value = historyId
                },

                onBackClicked = {
                    showHistory.value = false
                }
            )
        }

        // Show topic screen
        !startQuiz.value -> {

            TopicScreen(
                context = context,
                viewModel = viewModel,

                onTopicSelected = {
                    startQuiz.value = true
                    showSummary.value = false
                },

                onHistoryClicked = {
                    showHistory.value = true
                }
            )
        }

        // Show summary screen
        showSummary.value -> {

            SummaryScreen(
                viewModel = viewModel,

                onRestart = {
                    startQuiz.value = false
                    showSummary.value = false
                    showHistory.value = false
                }
            )
        }

        // Show quiz screen
        else -> {

            QuizScreen(
                viewModel = viewModel,

                onQuizFinished = {
                    showSummary.value = true
                }
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun StudentApplicationPreview() {

    StudentApplicationTheme(dynamicColor = false) {
        StudentApplication()
    }
}