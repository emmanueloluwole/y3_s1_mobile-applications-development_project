# FlashCard App 🎓

## What this project is about
This app is my take on a simple but powerful learning tool. It lets you create decks of flashcards, add questions and answers, and then quiz yourself to practice. I built it with **Jetpack Compose** for the UI, **Room** for local storage, and **WorkManager** for background tasks.

The goal was to make something clean, easy to use, and demo‑ready for my assignment — while showing off good architecture and modern Android practices.

---

## Features I’m proud of
- **Navigation that feels natural**  
  Six screens: Start, Home, Deck Detail, Add/Edit Deck, Add/Edit Card, Quiz Mode, and Settings. You can move between them smoothly thanks to Compose Navigation.

- **State that doesn’t break**  
  All UI state is managed in a `DeckViewModel` using StateFlow. Even if you rotate the screen, your decks and cards stay put.

- **Data that sticks**  
  Decks and cards are stored in a Room database with full CRUD support. Add, edit, delete — it all works.

- **Background cleanup**  
  A WorkManager job runs every 24 hours to tidy up empty decks. It’s invisible to the user but keeps the database clean.

- **Quiz mode that’s personal**  
  You can start a quiz from any deck, and it only shows the cards from that deck. No more mixing everything together.

- **Material 3 polish**  
  Buttons, typography, spacing — all styled with Material 3 so it looks consistent and modern.

---

## Testing
I covered testing in two ways:
- **Automated tests**:
    - Unit test for `DeckViewModel` (inserting a deck updates state).
    - Instrumentation test for navigation (clicking “Start Quiz” shows the quiz screen).

- **Manual demo tests**:
    - I added an “Add Test” button that creates a sample deck instantly. This makes it easy to show the app working during a demo.

---

## How to run it
1. Clone the repo branch :
   ```bash
   git clone https://github.com/emmanueloluwole/y3_s1_mobile-applications-development_project.git
## 📱 Optional Hardware Integration

To go beyond the core requirements, I integrated device hardware into the app:

- **Accelerometer (Shake Detection)**  
  In Quiz Mode, the app listens to the phone’s accelerometer.  
  When the user shakes the device strongly, the quiz automatically advances to the next card.  
  This provides a fun, hands‑free way to study and demonstrates hardware integration.