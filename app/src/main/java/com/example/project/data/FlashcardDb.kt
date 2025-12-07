package com.example.project.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [DeckEntity::class, CardEntity::class], version = 1)
abstract class FlashcardDb : RoomDatabase() {
    abstract fun deckDao(): DeckDao
}
