package com.example.project.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController


@Composable
fun HomeScreen(
    navController: NavController,
    deckViewModel: DeckViewModel = viewModel()
) {
    val decks = deckViewModel.decks
    var showCreateForm by remember { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            Text("My Decks", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(Modifier.height(24.dp))

            if (showCreateForm) {
                CreateDeckForm(
                    onCreate = { title, description ->
                        deckViewModel.addDeck(title, description)
                        showCreateForm = false
                    },
                    onCancel = { showCreateForm = false }
                )
            } else {
                if (decks.isEmpty()) {
                    Text("You have no decks yet.", color = Color.Gray)
                } else {
                    decks.forEach { deck ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f).clickable {
                                    navController.navigate("deckDetail/${deck.title}")
                                }
                            ) {
                                Text(deck.title, fontWeight = FontWeight.Bold, color = Color.Black)
                                Text(deck.description, color = Color.DarkGray)
                            }

                            Row {
                                OutlinedButton(
                                    onClick = { navController.navigate("addEditDeck") },
                                    modifier = Modifier.height(36.dp)
                                ) { Text("Edit", color = Color.Black) }

                                Spacer(Modifier.width(8.dp))

                                OutlinedButton(
                                    onClick = { deckViewModel.deleteDeck(deck.title) },
                                    modifier = Modifier.height(36.dp)
                                ) { Text("Delete", color = Color.Red) }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = { showCreateForm = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) {
                    Text("+ Add New Deck", color = Color.White)
                }
            }
        }
    }
}
