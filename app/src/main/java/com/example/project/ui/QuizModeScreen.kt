package com.example.project.ui

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.platform.LocalContext

// QuizModeScreen shows flashcards one by one in quiz mode.
// Users can tap to reveal answers, move through cards, and now shake the phone to shuffle.
@Composable
fun QuizModeScreen(
    navController: NavController,
    deckViewModel: DeckViewModel,
    deckTitle: String
) {
    // Collect state from ViewModel
    val uiState by deckViewModel.uiState.collectAsState()
    val deck = uiState.decks.find { it.title == deckTitle }
    val allCards = deck?.cards ?: emptyList()

    // Local state for quiz progress
    var currentIndex by remember { mutableStateOf(0) }
    var showAnswer by remember { mutableStateOf(false) }
    var quizComplete by remember { mutableStateOf(false) }

    // ✅ Hardware integration: Shake detection using accelerometer
    val context = LocalContext.current
    val sensorManager = remember { context.getSystemService(Context.SENSOR_SERVICE) as SensorManager }

    DisposableEffect(Unit) {
        val listener = object : SensorEventListener {
            private var lastShakeTime = 0L

            override fun onSensorChanged(event: SensorEvent?) {
                if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
                    val x = event.values[0]
                    val y = event.values[1]
                    val z = event.values[2]

                    // Calculate overall acceleration
                    val acceleration = Math.sqrt((x * x + y * y + z * z).toDouble())
                    val now = System.currentTimeMillis()

                    // Trigger shake if acceleration is strong enough and not too frequent
                    if (acceleration > 15 && now - lastShakeTime > 1000) {
                        lastShakeTime = now
                        if (currentIndex < allCards.size - 1) {
                            currentIndex++
                            showAnswer = false
                        } else {
                            quizComplete = true
                        }
                    }
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        sensorManager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_UI)

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    // Handle empty deck case
    if (allCards.isEmpty()) {
        Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No cards available for quiz.", color = Color.Gray)
                Spacer(Modifier.height(16.dp))
                Button(onClick = { navController.navigateUp() }) {
                    Text("Back")
                }
            }
        }
        return
    }

    // Handle quiz complete case
    if (quizComplete) {
        Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Quiz Complete",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(Modifier.height(16.dp))
                Text("🎉", style = MaterialTheme.typography.displayMedium)
                Spacer(Modifier.height(8.dp))
                Text("Great job!", style = MaterialTheme.typography.titleMedium, color = Color.Black)
                Spacer(Modifier.height(8.dp))
                Text(
                    "You've completed all ${allCards.size} cards.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )

                Spacer(Modifier.height(32.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = {
                            currentIndex = 0
                            showAnswer = false
                            quizComplete = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                    ) {
                        Text("Restart Quiz", color = Color.White)
                    }

                    OutlinedButton(
                        onClick = { navController.navigate("deckDetail/$deckTitle") }
                    ) {
                        Text("Back to Deck", color = Color.Black)
                    }
                }
            }
        }
        return
    }

    // Current card
    val card: Card = allCards[currentIndex]

    // Main quiz UI
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                deckTitle,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Card ${currentIndex + 1} of ${allCards.size}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
            Spacer(Modifier.height(32.dp))

            // Card UI: tap to reveal/hide answer
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showAnswer = !showAnswer }
                    .padding(horizontal = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9))
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (showAnswer) {
                        Text("Answer", fontWeight = FontWeight.Bold, color = Color.Black)
                        Spacer(Modifier.height(8.dp))
                        Text(card.back, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)
                        Spacer(Modifier.height(16.dp))
                        Text("Click to hide answer", color = Color.Black)
                    } else {
                        Text("Question", fontWeight = FontWeight.Bold, color = Color.Black)
                        Spacer(Modifier.height(8.dp))
                        Text(card.front, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)
                        Spacer(Modifier.height(16.dp))
                        Text("Click to reveal answer", color = Color.Black)
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            // Next/Finish button
            Button(
                onClick = {
                    if (currentIndex < allCards.size - 1) {
                        currentIndex++
                        showAnswer = false
                    } else {
                        quizComplete = true
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (currentIndex < allCards.size - 1) "Next Card" else "Finish",
                    color = Color.White
                )
            }
        }
    }
}
