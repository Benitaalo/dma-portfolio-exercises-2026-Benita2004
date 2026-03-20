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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quadrants.ui.theme.QuadrantsTheme
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource


// Main entry point of the app
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent is where we build the UI using  Compose instead of XML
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

@Composable
fun QuadrantsScreen() {

    // Column splits the screen vertically into two equal halves
    Column(modifier = Modifier.fillMaxSize()) {

        // First row (top half of screen)
        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {

            // First quadrant (top-left) shows Angola
            Quadrant(
                title = "Angola",
                imageRes = R.drawable.angola,
                backgroundColor = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f)
            )

            // Second quadrant (top-right) shows Nigeria
            Quadrant(
                title = "Nigeria",
                imageRes = R.drawable.nigeria,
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

            // Third quadrant (bottom-left) shows South Africa
            Quadrant(
                title = "South Africa",
                imageRes = R.drawable.south_africa,
                backgroundColor = Color(0xFFB69DF8),
                modifier = Modifier.weight(1f)
            )

            // Fourth quadrant (bottom-right) shows Eritrea
            Quadrant(
                title = "Eritrea",
                imageRes = R.drawable.eritrea,
                backgroundColor = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f)
            )
        }
    }
}



// Reusable composable that represents one flag quadrant
@Composable
fun Quadrant(
    title: String,
    imageRes: Int,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {

    // Column stacks the flag image above the country name
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Display the flag from drawable resources
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Display the country name below the flag
        Text(
            text = title,
            fontWeight = FontWeight.Bold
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