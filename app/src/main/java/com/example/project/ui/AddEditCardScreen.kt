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
fun AddEditCardScreen(
    navController: NavController,
    deckTitle: String,
    deckViewModel: DeckViewModel,
    frontArg: String? = null,
    backArg: String? = null
) {
    // ✅ Collect state from StateFlow
    val uiState by deckViewModel.uiState.collectAsState()
    val deck = uiState.decks.find { it.title == deckTitle }

    var front by remember { mutableStateOf(frontArg ?: "") }
    var back by remember { mutableStateOf(backArg ?: "") }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                if (frontArg == null) "Add New Card" else "Edit Card",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(value = front, onValueChange = { front = it }, label = { Text("Front (Question)") }, placeholder = { Text("Enter the question or term") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(value = back, onValueChange = { back = it }, label = { Text("Back (Answer)") }, placeholder = { Text("Enter the answer or definition") }, modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(24.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = {
                        if (frontArg == null) {
                            deckViewModel.addCardToDeck(deckTitle, front, back)
                        } else {
                            deckViewModel.editCard(deckTitle, frontArg, front, back)
                        }
                        navController.navigateUp()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) {
                    Text(if (frontArg == null) "Add Card" else "Save Changes", color = Color.White)
                }

                OutlinedButton(onClick = { navController.navigateUp() }) {
                    Text("Cancel", color = Color.Black)
                }

                if (frontArg != null) {
                    OutlinedButton(onClick = {
                        deckViewModel.deleteCard(deckTitle, frontArg)
                        navController.navigateUp()
                    }) {
                        Text("Delete Card", color = Color.Red)
                    }
                }
            }
        }
    }
}
