package com.example.project.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [DeckEntity::class, CardEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FlashcardDb : RoomDatabase() {

    abstract fun deckDao(): DeckDao

    companion object {
        @Volatile
        private var INSTANCE: FlashcardDb? = null

        fun getInstance(context: Context): FlashcardDb {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FlashcardDb::class.java,
                    "flashcard.db"
                )
                    //.fallbackToDestructiveMigration() // ✅ optional: clears DB if schema changes
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
