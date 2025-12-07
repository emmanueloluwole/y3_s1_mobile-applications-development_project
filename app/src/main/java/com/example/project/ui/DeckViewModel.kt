package com.example.project.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.example.project.data.DeckRepository
data class UiState(
    val decks: List<Deck> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
class DeckViewModel(private val repository: DeckRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    init {
        loadDecks()
    }

    fun loadDecks() {
        viewModelScope.launch {
            val decks = repository.getDecks()
            _uiState.update { it.copy(decks = decks) }
        }
    }

    fun addDeck(title: String, description: String) {
        viewModelScope.launch {
            repository.insertDeck(Deck(title, description))
            loadDecks()
        }
    }

    fun deleteDeck(title: String) {
        viewModelScope.launch {
            repository.deleteDeckByTitle(title)
            loadDecks()
        }
    }

    fun addCardToDeck(deckTitle: String, front: String, back: String) {
        viewModelScope.launch {
            repository.insertCard(deckTitle, Card(front, back))
            loadDecks()
        }
    }

    fun editCard(deckTitle: String, oldFront: String, newFront: String, newBack: String) {
        viewModelScope.launch {
            repository.updateCard(deckTitle, Card(newFront, newBack))
            loadDecks()
        }
    }

    fun deleteCard(deckTitle: String, front: String) {
        viewModelScope.launch {
            repository.deleteCard(deckTitle, front)
            loadDecks()
        }
    }
}
