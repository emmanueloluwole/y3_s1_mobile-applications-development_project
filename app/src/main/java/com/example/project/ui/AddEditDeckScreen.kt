package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.project.ui.DeckViewModel

@Composable
fun AddEditDeckScreen(
    navController: NavController,
    deckViewModel: DeckViewModel // ✅ no default viewModel() here
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            Text("Create New Deck", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.Black)

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Deck Title") },
                placeholder = { Text("e.g., Spanish Vocabulary") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                placeholder = { Text("What is this deck about?") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = {
                        if (title.isNotBlank()) {
                            deckViewModel.addDeck(title, description) // ✅ now updates the same list
                            navController.navigate("home") {
                                popUpTo("addEditDeck") { inclusive = true }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) {
                    Text("Create Deck", color = Color.White)
                }

                OutlinedButton(
                    onClick = {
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

