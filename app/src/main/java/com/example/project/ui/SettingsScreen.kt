package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// The SettingsScreen gives users control over app preferences.
// It includes appearance options, notifications, account management, and app info.
@Composable
fun SettingsScreen(navController: NavController) {
    // Local state for toggles (these would normally be saved in DataStore or ViewModel)
    var darkMode by remember { mutableStateOf(false) }
    var remindersEnabled by remember { mutableStateOf(true) }

    // Surface provides the background for the screen
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            // Screen heading
            Text("Settings", style = MaterialTheme.typography.headlineMedium, color = Color.Black)

            Spacer(Modifier.height(24.dp))

            // Appearance section
            Text("Appearance", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Toggle for Dark Mode
                Text("Dark Mode", modifier = Modifier.weight(1f))
                Switch(checked = darkMode, onCheckedChange = { darkMode = it })
            }

            Spacer(Modifier.height(24.dp))

            // Notifications section
            Text("Notifications", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Toggle for study reminders
                Text("Study Reminders", modifier = Modifier.weight(1f))
                Switch(checked = remindersEnabled, onCheckedChange = { remindersEnabled = it })
            }

            Spacer(Modifier.height(24.dp))

            // Account section
            Text("Account", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Text("Email: user@example.com", color = Color.DarkGray)
            Spacer(Modifier.height(8.dp))
            // Change password button (logic not yet implemented)
            OutlinedButton(onClick = { /* Change password logic */ }) {
                Text("Change Password")
            }

            Spacer(Modifier.height(16.dp))
            // Warning text for account deletion
            Text("Permanently delete your account and data", color = Color.Red)
            Button(
                onClick = { /* Delete account logic */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Delete Account", color = Color.White)
            }

            Spacer(Modifier.height(24.dp))

            // About section
            Text("About", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Text("Version 1.0.0", color = Color.DarkGray)
            Text("© 2025 FlashCard App", color = Color.DarkGray)

            Spacer(Modifier.height(32.dp))

            // Log Out button returns the user to the Start screen
            Button(
                onClick = {
                    navController.navigate("start") {
                        // Clear Home from the back stack so user can’t go back after logging out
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
