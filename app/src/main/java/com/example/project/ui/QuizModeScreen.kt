package com.example.project.ui


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun QuizModeScreen(navController: NavController) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            Text("Quiz Mode", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(Modifier.height(16.dp))
            Text("Flashcard quiz interface will go here.", color = Color.Gray)
            Spacer(Modifier.height(24.dp))
            Button(onClick = { navController.navigateUp() }, colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
                Text("Back", color = Color.White)
            }
        }
    }
}