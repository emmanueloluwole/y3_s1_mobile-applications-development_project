package com.example.project

enum class FlashCardScreen(val route: String) {
    Start("start"),
    Home("home"),
    DeckDetail("deckDetail/{deckTitle}"),
    AddEditDeck("addEditDeck"),
    AddEditCard("addEditCard/{deckTitle}"),
    QuizMode("quizMode"),
    Settings("settings")
}
