package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun SettingsScreen(navController: NavController) {
    var darkMode by remember { mutableStateOf(false) }
    var remindersEnabled by remember { mutableStateOf(true) }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Settings", style = MaterialTheme.typography.headlineMedium, color = Color.Black)

            Spacer(Modifier.height(24.dp))

            // Appearance
            Text("Appearance", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Dark Mode", modifier = Modifier.weight(1f))
                Switch(checked = darkMode, onCheckedChange = { darkMode = it })
            }

            Spacer(Modifier.height(24.dp))

            // Notifications
            Text("Notifications", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Study Reminders", modifier = Modifier.weight(1f))
                Switch(checked = remindersEnabled, onCheckedChange = { remindersEnabled = it })
            }

            Spacer(Modifier.height(24.dp))

            // Account
            Text("Account", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Text("Email: user@example.com", color = Color.DarkGray)
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = { /* Change password logic */ }) {
                Text("Change Password")
            }

            Spacer(Modifier.height(16.dp))
            Text("Permanently delete your account and data", color = Color.Red)
            Button(
                onClick = { /* Delete account logic */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Delete Account", color = Color.White)
            }

            Spacer(Modifier.height(24.dp))

            // About
            Text("About", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Text("Version 1.0.0", color = Color.DarkGray)
            Text("© 2025 FlashCard App", color = Color.DarkGray)

            Spacer(Modifier.height(32.dp))

            // Log Out button to return to welcome screen
            Button(
                onClick = {
                    navController.navigate("start") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Log Out", color = Color.White)
            }
        }
    }
}
