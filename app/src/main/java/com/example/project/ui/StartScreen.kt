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
import com.example.project.FlashCardScreen

@Composable
fun StartScreen(navController: NavController) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(
            modifier = Modifier.fillMaxSize().padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("FlashCard App", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(Modifier.height(16.dp))
            Text("Master any subject with smart flashcards.\nStudy smarter, not harder.", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = Color.DarkGray)
            Spacer(Modifier.height(32.dp))
            Button(onClick = { navController.navigate(FlashCardScreen.Home.route) }, modifier = Modifier.fillMaxWidth().height(48.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
                Text("Sign Up", color = Color.White)
            }
            Spacer(Modifier.height(16.dp))
            OutlinedButton(onClick = { navController.navigate(FlashCardScreen.Home.route) }, modifier = Modifier.fillMaxWidth().height(48.dp)) {
                Text("Log In", color = Color.Black)
            }
            Spacer(Modifier.height(32.dp))
            Text("Start your learning journey today", style = MaterialTheme.typography.bodySmall, color = Color.Gray, textAlign = TextAlign.Center)
        }
    }
}