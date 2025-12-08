package com.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.project.data.FlashcardDb
import com.example.project.data.DeckRepository
import com.example.project.ui.DeckViewModel
import com.example.project.FlashCardApp
import com.example.project.ui.theme.ProjectTheme

// MainActivity is the entry point of the app.
// It sets up the database, repository, ViewModel, and launches the Compose UI.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Enable edge-to-edge layout (content can draw behind system bars)
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Build the Room database instance.
        // This creates or opens the local "flashcard.db" file on the device.
        val db = Room.databaseBuilder(
            applicationContext,
            FlashcardDb::class.java,
            "flashcard.db"
        ).build()

        // Create a repository that acts as the middle layer
        // between the database and the ViewModel.
        val repository = DeckRepository(db.deckDao())

        // Provide the repository to the ViewModel using a factory.
        // This ensures the ViewModel has access to the database operations.
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return DeckViewModel(repository) as T
            }
        }

        // Set the UI content of the activity.
        // Apply the app theme, create the ViewModel, and pass it into FlashCardApp.
        setContent {
            ProjectTheme {
                val deckViewModel: DeckViewModel = viewModel(factory = factory)
                FlashCardApp(deckViewModel) // Launch the main app composable with ViewModel injected
            }
        }
    }
}
