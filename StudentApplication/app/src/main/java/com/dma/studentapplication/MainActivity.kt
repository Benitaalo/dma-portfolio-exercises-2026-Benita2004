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

    if (!startQuiz.value) {

        TopicScreen(
            context = androidx.compose.ui.platform.LocalContext.current,
            viewModel = viewModel,
            onTopicSelected = {
                startQuiz.value = true
            }
        )

    } else {

        QuizScreen(
            viewModel = viewModel,
            onQuizFinished = {
                // Summary screen will be added next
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
