package com.example.project.data

import androidx.room.Entity

@Entity(
    tableName = "cards",
    primaryKeys = ["deckTitle", "front"]
)
data class CardEntity(
    val deckTitle: String,
    val front: String,
    val back: String
)
