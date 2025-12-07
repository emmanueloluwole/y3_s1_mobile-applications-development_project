package com.example.project.data

import com.example.project.ui.Deck
import com.example.project.ui.Card

class DeckRepository(private val dao: DeckDao) {

    private fun mapDecksWithCards(decks: List<DeckEntity>, cards: List<CardEntity>): List<Deck> {
        val grouped = cards.groupBy { it.deckTitle }
        return decks.map { d ->
            Deck(
                title = d.title,
                description = d.description,
                cards = grouped[d.title]?.map { Card(it.front, it.back) }?.toMutableList() ?: mutableListOf()

            )
        }
    }

    suspend fun getDecks(): List<Deck> {
        val decks = dao.getDecks()
        val cards = decks.flatMap { dao.getCards(it.title) }
        return mapDecksWithCards(decks, cards)
    }

    suspend fun insertDeck(deck: Deck) =
        dao.insertDeck(DeckEntity(deck.title, deck.description))

    suspend fun updateDeck(deck: Deck) =
        dao.updateDeck(DeckEntity(deck.title, deck.description))

    suspend fun deleteDeckByTitle(title: String) =
        dao.deleteDeck(title)

    suspend fun insertCard(deckTitle: String, card: Card) =
        dao.insertCard(CardEntity(deckTitle, card.front, card.back))

    suspend fun updateCard(deckTitle: String, updated: Card) =
        dao.insertCard(CardEntity(deckTitle, updated.front, updated.back))

    suspend fun deleteCard(deckTitle: String, front: String) =
        dao.deleteCard(deckTitle, front)
}
