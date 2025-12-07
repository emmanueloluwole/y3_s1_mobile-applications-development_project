package com.example.project.ui

data class Deck(
    val title: String,
    val description: String,
    val cards: MutableList<Card> = mutableListOf()
)

data class Card(
    var front: String,
    var back: String
)
