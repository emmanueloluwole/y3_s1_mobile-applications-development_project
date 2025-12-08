package com.example.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
//create formdeck
@Composable
fun CreateDeckForm(onCreate: (String, String) -> Unit, onCancel: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Create New Deck", style = MaterialTheme.typography.titleLarge, color = Color.Black)

        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Deck Title") }, placeholder = { Text("e.g., Spanish Vocabulary") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, placeholder = { Text("What is this deck about?") }, modifier = Modifier.fillMaxWidth())

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { onCreate(title, description) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
                Text("Create Deck", color = Color.White)
            }
            OutlinedButton(onClick = onCancel) {
                Text("Cancel", color = Color.Black)
            }
        }
    }
}