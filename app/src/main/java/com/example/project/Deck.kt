package com.example.project

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.mutableStateListOf

data class Deck(
    var title: String,
    var description: String,
    val cards: SnapshotStateList<Card> = mutableStateListOf() // ✅ state list
)

data class Card(
    var front: String,
    var back: String
)
