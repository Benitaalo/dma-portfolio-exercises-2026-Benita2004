package com.dma.studentapplication

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.dma.studentapplication.ui.screens.HistoryDetailScreen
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

    val navController = rememberNavController()

    val viewModel = remember {
        QuizViewModel(
            application = context.applicationContext as Application
        )
    }

    NavHost(
        navController = navController,
        startDestination = "topic"
    ) {

        composable("topic") {
            TopicScreen(
                context = context,
                viewModel = viewModel,

                onTopicSelected = {
                    navController.navigate("quiz")
                },

                onHistoryClicked = {
                    navController.navigate("history")
                }
            )
        }

        composable("quiz") {
            QuizScreen(
                viewModel = viewModel,

                onQuizFinished = {
                    navController.navigate("summary")
                }
            )
        }

        composable("summary") {
            SummaryScreen(
                viewModel = viewModel,

                onRestart = {
                    viewModel.resetQuiz()

                    navController.navigate("topic") {
                        popUpTo("topic") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("history") {
            HistoryScreen(
                viewModel = viewModel,

                onHistoryClicked = { historyId ->
                    navController.navigate("historyDetail/$historyId")
                },

                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "historyDetail/{historyId}",
            arguments = listOf(
                navArgument("historyId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val historyId =
                backStackEntry.arguments?.getInt("historyId") ?: 0

            HistoryDetailScreen(
                viewModel = viewModel,
                historyId = historyId,

                onBackClicked = {
                    navController.popBackStack()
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