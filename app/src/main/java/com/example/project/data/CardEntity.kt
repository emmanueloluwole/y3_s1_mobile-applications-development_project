package com.example.project.data

import androidx.room.Entity


@Entity(
    tableName = "cards",
    // We use a composite primary key: deckTitle + front.
    // This ensures that within a deck, each card's "front" text is unique.
    primaryKeys = ["deckTitle", "front"]
)
data class CardEntity(
    // The title of the deck this card belongs to
    val deckTitle: String,

    // The front side of the card (usually the question or prompt)
    val front: String,

    // The back side of the card (usually the answer or explanation)
    val back: String
)
