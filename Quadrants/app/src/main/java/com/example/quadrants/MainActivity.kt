package com.example.quadrants

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quadrants.ui.theme.QuadrantsTheme

// Main entry point of the app
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent is used to define the UI using Jetpack Compose
        setContent {

            // Applying the app theme to ensure consistent styling
            QuadrantsTheme {

                // Surface acts as a container for the UI and applies background colour
                Surface(
                    modifier = Modifier.fillMaxSize(), // makes it take full screen
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Calling the main composable that builds the quadrant layout
                    QuadrantsScreen()
                }
            }
        }
    }
}

// This composable builds the full screen layout (2x2 grid)
@Composable
fun QuadrantsScreen() {

    // Column splits the screen vertically into two equal halves
    Column(modifier = Modifier.fillMaxSize()) {

        // First row (top half of screen)
        Row(
            modifier = Modifier
                .weight(1f) // takes half of the screen height
                .fillMaxWidth()
        ) {

            // First quadrant (top-left)
            Quadrant(
                title = stringResource(R.string.first_title), // pulls text from strings.xml
                message = stringResource(R.string.first_description),
                backgroundColor = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f) // takes half of row width
            )

            // Second quadrant (top-right)
            Quadrant(
                title = stringResource(R.string.second_title),
                message = stringResource(R.string.second_description),
                backgroundColor = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f)
            )
        }

        // Second row (bottom half of screen)
        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {

            // Third quadrant (bottom-left)
            Quadrant(
                title = stringResource(R.string.third_title),
                message = stringResource(R.string.third_description),
                backgroundColor = Color(0xFFB69DF8),
                modifier = Modifier.weight(1f)
            )

            // Fourth quadrant (bottom-right)
            Quadrant(
                title = stringResource(R.string.fourth_title),
                message = stringResource(R.string.fourth_description),
                backgroundColor = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

// Reusable composable that represents a single quadrant box
@Composable
fun Quadrant(
    title: String,
    message: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {

    // Column used to stack title and message vertically
    Column(
        modifier = modifier
            .fillMaxSize() // fills its allocated space
            .background(backgroundColor) // sets background colour for each quadrant
            .padding(16.dp), // adds spacing inside the box
        verticalArrangement = Arrangement.Center, // centres content vertically
        horizontalAlignment = Alignment.CenterHorizontally // centres content horizontally
    ) {

        // Title text (bold for emphasis)
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp) // space between title and description
        )

        // Description text (justified for better readability)
        Text(
            text = message,
            textAlign = TextAlign.Justify
        )
    }
}

// Preview function to visualise the UI in Android Studio without running the app
@Preview(showBackground = true)
@Composable
fun QuadrantsPreview() {
    QuadrantsTheme {
        QuadrantsScreen()
    }
}