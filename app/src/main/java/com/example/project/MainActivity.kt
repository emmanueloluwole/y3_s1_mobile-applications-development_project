package com.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project.ui.theme.ProjectTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectTheme {
                // Call StartScreen
                StartScreen()
            }
        }
    }
}

// StartScreen
@Composable
fun StartScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White // Background color of the screen
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp), // Add horizontal padding for consistent spacing
            verticalArrangement = Arrangement.Center, // Center content vertically
            horizontalAlignment = Alignment.CenterHorizontally // Center content horizontally
        ) {
            // App title
            Text(
                text = "FlashCard App",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp)) // Space between title and tagline

            // Tagline text
            Text(
                text = "Master any subject with smart flashcards.\nStudy smarter, not harder.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(32.dp)) // Space before buttons

            // Sign Up button
            Button(
                onClick = { /* TODO: Navigate to Sign Up screen */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Sign Up", color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Log In button (secondary action)
            OutlinedButton(
                onClick = { /* TODO: Navigate to Log In screen */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Black)
            ) {
                Text("Log In")
            }

            Spacer(modifier = Modifier.height(32.dp))


            Text(
                text = "Start your learning journey today",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}

// Preview
@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun StartScreenPreview() {
    ProjectTheme {
        StartScreen()
    }
}

