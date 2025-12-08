package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun StartScreen(navController: NavController) {
    // Surface provides the background for the screen
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        // Column arranges everything vertically in the center of the screen
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // App title at the top
            Text(
                "FlashCard App",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(12.dp))

            // Short tagline explaining the purpose of the app
            Text(
                "Master any subject with smart flashcards. Study smarter, not harder.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.DarkGray,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(24.dp))

            // Row holds the Sign Up and Log In buttons side by side
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // Sign Up button
                Button(
                    onClick = {
                        // Navigate to Home and remove Start from the back stack
                        navController.navigate("home") {
                            popUpTo("start") { inclusive = true }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) { Text("Sign Up", color = Color.White) }

                // Log In button
                OutlinedButton(
                    onClick = {
                        // Same navigation as Sign Up: goes to Home
                        navController.navigate("home") {
                            popUpTo("start") { inclusive = true }
                        }
                    }
                ) { Text("Log In", color = Color.Black) }
            }

            Spacer(Modifier.height(24.dp))

            // Motivational footer text
            Text(
                "Start your learning journey today",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}
