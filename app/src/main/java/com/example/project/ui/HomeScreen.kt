package com.example.project.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.layout.statusBarsPadding

@Composable
fun HomeScreen(navController: NavController, deckViewModel: DeckViewModel) {
    val decks = deckViewModel.decks

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Box {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding() // ✅ aligns with system bar
                    .padding(horizontal = 24.dp) // ✅ horizontal only
            ) {
                // Header row aligned with top bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 0.dp), // ✅ no extra top padding
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Home, contentDescription = "My Decks", tint = Color.Black)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "My Decks",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(Modifier.height(24.dp))

                if (decks.isEmpty()) {
                    Text("You have no decks yet.", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
                    Spacer(Modifier.height(24.dp))
                    Button(
                        onClick = { navController.navigate("addEditDeck") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                    ) {
                        Text("✦ Add New Deck", color = Color.White)
                    }
                } else {
                    decks.forEach { deck ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable {
                                    navController.navigate("deckDetail/${deck.title}")
                                },
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(deck.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.Black)
                                Spacer(Modifier.height(4.dp))
                                Text(deck.description, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                                Spacer(Modifier.height(4.dp))
                                Text("${deck.cards.size} cards", style = MaterialTheme.typography.bodySmall, color = Color.DarkGray)
                            }
                        }
                    }

                    Spacer(Modifier.height(32.dp))

                    Button(
                        onClick = { navController.navigate("addEditDeck") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                    ) {
                        Text("+ Add New Deck", color = Color.White)
                    }
                }
            }

            // Floating Action Button
            FloatingActionButton(
                onClick = { navController.navigate("addEditDeck") },
                containerColor = Color.Black,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(24.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Deck", tint = Color.White)
            }
        }
    }
}
