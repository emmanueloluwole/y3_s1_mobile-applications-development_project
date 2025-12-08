package com.example.project

// This enum holds all the navigation routes used in the app.
// Each screen in the app has a unique route string that NavController uses
// to know where to go when we navigate.
enum class FlashCardScreen(val route: String) {

    // The very first screen users see when they open the app
    Start("start"),

    // The home screen that lists all decks
    Home("home"),

    // A detail screen for a specific deck, showing its cards
    // The {deckTitle} part is a placeholder that gets replaced with the actual deck name
    DeckDetail("deckDetail/{deckTitle}"),

    // Screen for adding a new deck or editing an existing one
    AddEditDeck("addEditDeck"),

    // Screen for adding or editing a card inside a specific deck
    // Again, {deckTitle} is replaced with the deck’s name
    AddEditCard("addEditCard/{deckTitle}"),

    // Quiz mode screen where the user practices cards from a chosen deck
    QuizMode("quizMode"),

    // Settings screen for app preferences
    Settings("settings")
}
