package com.example.project

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.mutableStateListOf

data class Deck(
    val title: String,
    val description: String,
    val cards: MutableList<Card> = mutableListOf()
)

data class Card(
    var front: String,
    var back: String
)
