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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // ✅ Build Room database
        val db = Room.databaseBuilder(
            applicationContext,
            FlashcardDb::class.java,
            "flashcard.db"
        ).build()

        // ✅ Create repository
        val repository = DeckRepository(db.deckDao())

        // ✅ Provide repository to ViewModel via factory
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return DeckViewModel(repository) as T
            }
        }

        setContent {
            ProjectTheme {
                val deckViewModel: DeckViewModel = viewModel(factory = factory)
                FlashCardApp(deckViewModel) // ✅ Pass ViewModel into your app
            }
        }
    }
}
