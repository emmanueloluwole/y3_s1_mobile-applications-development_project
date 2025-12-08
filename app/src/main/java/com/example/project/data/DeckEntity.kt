package com.example.project.data

import androidx.room.Entity
import androidx.room.PrimaryKey
//deck entity
@Entity(tableName = "decks")
data class DeckEntity(
    @PrimaryKey val title: String,
    val description: String
)
