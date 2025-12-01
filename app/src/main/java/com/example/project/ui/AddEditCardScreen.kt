package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.project.ui.DeckViewModel

@Composable
fun AddEditCardScreen(
    navController: NavController,
    deckTitle: String,
    deckViewModel: DeckViewModel = viewModel(),
    frontArg: String? = null,
    backArg: String? = null
) {
    var front by remember { mutableStateOf(frontArg ?: "") }
    var back by remember { mutableStateOf(backArg ?: "") }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                if (frontArg == null) "Add Card to $deckTitle" else "Edit Card in $deckTitle",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(value = front, onValueChange = { front = it }, label = { Text("Front") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = back, onValueChange = { back = it }, label = { Text("Back") }, modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(24.dp))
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
            ) { Text("Save Card", color = Color.White) }
        }
    }
}
