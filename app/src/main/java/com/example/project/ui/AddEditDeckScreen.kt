package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// This screen lets the user create a new deck or edit an existing one.
// It has two text fields (title and description) and two buttons (Create Deck and Cancel).
@Composable
fun AddEditDeckScreen(
    navController: NavController,
    deckViewModel: DeckViewModel
) {
    // Local state for the text fields
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    // Surface provides the background for the screen
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        // Column arranges everything vertically with padding
        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            // Screen heading
            Text(
                "Create New Deck",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(Modifier.height(16.dp))

            // Text field for deck title
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Deck Title") },
                placeholder = { Text("e.g., Spanish Vocabulary") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // Text field for deck description
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                placeholder = { Text("What is this deck about?") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            // Row holds the Create and Cancel buttons side by side
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // Create Deck button
                Button(
                    onClick = {
                        // Only create if the title is not blank
                        if (title.isNotBlank()) {
                            // Add the new deck via ViewModel
                            deckViewModel.addDeck(title, description)
                            // Navigate back to Home and remove this screen from the back stack
                            navController.navigate("home") {
                                popUpTo("addEditDeck") { inclusive = true }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) {
                    Text("Create Deck", color = Color.White)
                }

                // Cancel button
                OutlinedButton(
                    onClick = {
                        // Just go back to Home without saving
                        navController.navigate("home") {
                            popUpTo("addEditDeck") { inclusive = true }
                        }
                    }
                ) {
                    Text("Cancel", color = Color.Black)
                }
            }
        }
    }
}
