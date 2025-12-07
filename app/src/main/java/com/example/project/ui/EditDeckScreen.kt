package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun EditDeckScreen(
    navController: NavController,
    deckTitle: String,
    deckViewModel: DeckViewModel
) {
    // ✅ Collect state from StateFlow
    val uiState by deckViewModel.uiState.collectAsState()
    val deck = uiState.decks.find { it.title == deckTitle }

    var title by remember { mutableStateOf(deck?.title ?: "") }
    var description by remember { mutableStateOf(deck?.description ?: "") }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Edit Deck", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.Black)

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Deck Title") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(24.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = {
                        deck?.let {
                            deckViewModel.deleteDeck(deckTitle)
                            deckViewModel.addDeck(title, description)
                        }
                        navController.navigate("home") {
                            popUpTo("editDeck/$deckTitle") { inclusive = true }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) {
                    Text("Save Changes", color = Color.White)
                }

                OutlinedButton(
                    onClick = {
                        navController.navigate("home") {
                            popUpTo("editDeck/$deckTitle") { inclusive = true }
                        }
                    }
                ) {
                    Text("Cancel", color = Color.Black)
                }

                OutlinedButton(
                    onClick = {
                        deckViewModel.deleteDeck(deckTitle)
                        navController.navigate("home") {
                            popUpTo("editDeck/$deckTitle") { inclusive = true }
                        }
                    }
                ) {
                    Text("Delete Deck", color = Color.Red)
                }
            }
        }
    }
}
