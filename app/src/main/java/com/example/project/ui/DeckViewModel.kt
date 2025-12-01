package com.example.project.ui
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.project.Card
import com.example.project.Deck
class DeckViewModel : ViewModel() {
    val decks = mutableStateListOf<Deck>()

    fun addDeck(title: String, description: String) {
        decks.add(Deck(title, description))
    }

    fun deleteDeck(title: String) {
        decks.removeAll { it.title == title }
    }

    fun addCardToDeck(deckTitle: String, front: String, back: String) {
        decks.find { it.title == deckTitle }?.cards?.add(Card(front, back))
    }

    fun editCard(deckTitle: String, oldFront: String, newFront: String, newBack: String) {
        decks.find { it.title == deckTitle }?.cards
            ?.find { it.front == oldFront }
            ?.apply { front = newFront; back = newBack }
    }

    fun deleteCard(deckTitle: String, front: String) {
        decks.find { it.title == deckTitle }?.cards?.removeAll { it.front == front } // ✅ triggers recomposition
    }
}