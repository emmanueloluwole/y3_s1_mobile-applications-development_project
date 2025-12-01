package com.example.project


data class Deck(
    var title: String,
    var description: String,
    val cards: MutableList<Card> = mutableListOf()
)

data class Card(
    var front: String,
    var back: String
)
