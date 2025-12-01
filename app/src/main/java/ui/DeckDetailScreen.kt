package ui




import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController


@Composable
fun DeckDetailScreen(navController: NavController, deckTitle: String, deckViewModel: DeckViewModel) {
    val deck = deckViewModel.decks.find { it.title == deckTitle }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(deckTitle, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(Modifier.height(16.dp))

            deck?.cards?.forEach { card ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Front: ${card.front}", fontWeight = FontWeight.Bold, color = Color.Black)
                        Text("Back: ${card.back}", color = Color.DarkGray)
                    }
                    Row {
                        OutlinedButton(
                            onClick = { navController.navigate("addEditCard/$deckTitle?front=${card.front}") },
                            modifier = Modifier.height(36.dp)
                        ) { Text("Edit", color = Color.Black) }

                        Spacer(Modifier.width(8.dp))

                        OutlinedButton(
                            onClick = { deckViewModel.deleteCard(deckTitle, card.front) },
                            modifier = Modifier.height(36.dp)
                        ) { Text("Delete", color = Color.Red) }
                    }
                }
            }


            Spacer(Modifier.height(24.dp))
            Button(onClick = { navController.navigate("addEditCard/$deckTitle") }, colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
                Text("Add Card", color = Color.White)
            }
        }
    }
}

