package com.example.project.data

import androidx.room.*

@Dao
interface DeckDao {

    // Deck CRUD
    @Query("SELECT * FROM decks")
    suspend fun getDecks(): List<DeckEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeck(deck: DeckEntity)

    @Update
    suspend fun updateDeck(deck: DeckEntity)

    @Query("DELETE FROM decks WHERE title = :title")
    suspend fun deleteDeck(title: String)

    //  Card CRUD
    @Query("SELECT * FROM cards WHERE deckTitle = :deckTitle")
    suspend fun getCards(deckTitle: String): List<CardEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCard(card: CardEntity)

    @Update
    suspend fun updateCard(card: CardEntity)

    @Query("DELETE FROM cards WHERE deckTitle = :deckTitle AND front = :front")
    suspend fun deleteCard(deckTitle: String, front: String)

    //  Cleanup query for WorkManager
    // Deletes decks that have no cards associated with them
    @Query("DELETE FROM decks WHERE title NOT IN (SELECT DISTINCT deckTitle FROM cards)")
    suspend fun deleteEmptyDecks()
}
