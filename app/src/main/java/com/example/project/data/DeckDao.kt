package com.example.project.data

import androidx.room.*

@Dao
interface DeckDao {
    @Query("SELECT * FROM decks")
    suspend fun getDecks(): List<DeckEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeck(deck: DeckEntity)

    @Update
    suspend fun updateDeck(deck: DeckEntity)

    @Query("DELETE FROM decks WHERE title = :title")
    suspend fun deleteDeck(title: String)

    @Query("SELECT * FROM cards WHERE deckTitle = :deckTitle")
    suspend fun getCards(deckTitle: String): List<CardEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCard(card: CardEntity)

    @Update
    suspend fun updateCard(card: CardEntity)

    @Query("DELETE FROM cards WHERE deckTitle = :deckTitle AND front = :front")
    suspend fun deleteCard(deckTitle: String, front: String)
}
