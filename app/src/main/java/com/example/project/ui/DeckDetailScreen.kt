package com.example.project.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.project.ui.DeckViewModel
import com.example.project.Card

@Composable
fun DeckDetailScreen(
    navController: NavController,
    deckTitle: String,
    deckViewModel: DeckViewModel = viewModel()
) {
    val deck = deckViewModel.decks.find { it.title == deckTitle }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(deckTitle, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(Modifier.height(16.dp))

            if (deck == null) {
                Text("Deck not found.", color = Color.Gray)
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(deck.cards, key = { it.front }) { card: Card ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable {
                                    navController.navigate("addEditCard/$deckTitle?front=${card.front}&back=${card.back}")
                                },
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Front: ${card.front}", fontWeight = FontWeight.Bold, color = Color.Black)
                                Text("Back: ${card.back}", color = Color.DarkGray)
                            }
                            Row {
                                OutlinedButton(
                                    onClick = {
                                        navController.navigate("addEditCard/$deckTitle?front=${card.front}&back=${card.back}")
                                    },
                                    modifier = Modifier.height(36.dp)
                                ) { Text("Edit", color = Color.Black) }

                                Spacer(Modifier.width(8.dp))

                                OutlinedButton(
                                    onClick = {
                                        deckViewModel.deleteCard(deckTitle, card.front) // ✅ UI updates instantly
                                    },
                                    modifier = Modifier.height(36.dp)
                                ) { Text("Delete", color = Color.Red) }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
            Button(
                onClick = { navController.navigate("addEditCard/$deckTitle") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Add Card", color = Color.White)
            }
        }
    }
}
