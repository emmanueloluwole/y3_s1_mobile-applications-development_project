package com.example.project.ui
//deck data
data class Deck(
    val title: String,
    val description: String,
    val cards: MutableList<Card> = mutableListOf()
)
//card data
data class Card(
    var front: String,
    var back: String
)
