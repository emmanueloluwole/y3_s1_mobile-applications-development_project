package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DeckDetailScreen(
    navController: NavController,
    deckTitle: String,
    deckViewModel: DeckViewModel
) {
    // Collect state from StateFlow
    val uiState by deckViewModel.uiState.collectAsState()
    val deck = uiState.decks.find { it.title == deckTitle }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            // 🔙 Back + Title
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    deckTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Spacer(Modifier.height(16.dp))

            //  Action Buttons
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { navController.navigate("quizMode/$deckTitle") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) {
                    Text("Start Quiz", color = Color.White)
                }


                OutlinedButton(
                    onClick = { navController.navigate("addEditCard/$deckTitle") }
                ) {
                    Text("+ Add Card", color = Color.Black)
                }
            }

            Spacer(Modifier.height(24.dp))

            //  Card List
            if (deck == null) {
                Text("Deck not found.", color = Color.Gray)
            } else if (deck.cards.isEmpty()) {
                Text("No cards yet. Add one to get started!", color = Color.Gray)
            } else {
                deck.cards.forEach { card: Card ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Front:", fontWeight = FontWeight.Bold, color = Color.Black)
                            Text(card.front, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)

                            Spacer(Modifier.height(8.dp))

                            Text("Back:", fontWeight = FontWeight.Bold, color = Color.Black)
                            Text(card.back, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)

                            Spacer(Modifier.height(12.dp))

                            OutlinedButton(
                                onClick = {
                                    navController.navigate("addEditCard/$deckTitle?front=${card.front}&back=${card.back}")
                                },
                                modifier = Modifier.align(Alignment.End)
                            ) {
                                Text("Edit Card", color = Color.Black)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            OutlinedButton(
                onClick = {
                    deckViewModel.deleteDeck(deckTitle)
                    navController.navigate("home") {
                        popUpTo("deckDetail/$deckTitle") { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red)
            ) {
                Text("Delete Deck")
            }
        }
    }
}
