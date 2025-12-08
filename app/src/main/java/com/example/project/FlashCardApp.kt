package com.example.project

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import com.example.project.ui.*
import com.example.project.work.CleanupWorker
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.ExistingPeriodicWorkPolicy
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashCardApp(deckViewModel: DeckViewModel) {
    // Navigation controller keeps track of where we are in the app
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: FlashCardScreen.Start.route

    // When the app launches, schedule a background cleanup job
    // This job runs every 24 hours and deletes empty decks
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        val workRequest = PeriodicWorkRequestBuilder<CleanupWorker>(
            24, TimeUnit.HOURS // repeat every 24 hours
        ).build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "cleanupWork",                 // give the job a unique name
            ExistingPeriodicWorkPolicy.KEEP, // don’t duplicate if already scheduled
            workRequest
        )
    }

    // Scaffold provides the basic screen layout: top bar + content area
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    // Only show a spacer if we’re not on the start screen
                    if (currentRoute != FlashCardScreen.Start.route) {
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                },
                navigationIcon = {
                    // Show a back arrow when not on Start or Home
                    if (currentRoute != FlashCardScreen.Start.route && currentRoute != FlashCardScreen.Home.route) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
                actions = {
                    // Show settings icon everywhere except the Start screen
                    if (currentRoute != FlashCardScreen.Start.route) {
                        IconButton(onClick = { navController.navigate("settings") }) {
                            Icon(Icons.Filled.Settings, contentDescription = "Settings")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        // NavHost defines all the screens and how we move between them
        NavHost(
            navController = navController,
            startDestination = FlashCardScreen.Start.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Start screen (entry point)
            composable(FlashCardScreen.Start.route) { StartScreen(navController) }

            // Home screen showing all decks
            composable(FlashCardScreen.Home.route) { HomeScreen(navController, deckViewModel) }

            // Deck detail screen (shows cards in a deck)
            composable("deckDetail/{deckTitle}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                DeckDetailScreen(navController, deckTitle, deckViewModel)
            }

            // Add or edit a deck
            composable(FlashCardScreen.AddEditDeck.route) {
                AddEditDeckScreen(navController, deckViewModel)
            }

            // Edit an existing deck
            composable("editDeck/{deckTitle}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                EditDeckScreen(navController, deckTitle, deckViewModel)
            }

            // Add or edit a card inside a deck
            composable("addEditCard/{deckTitle}?front={front}&back={back}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                val frontArg = backStackEntry.arguments?.getString("front")
                val backArg = backStackEntry.arguments?.getString("back")
                AddEditCardScreen(navController, deckTitle, deckViewModel, frontArg, backArg)
            }

            // Quiz mode for a specific deck
            composable("quizMode/{deckTitle}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                QuizModeScreen(navController, deckViewModel, deckTitle)
            }

            // Settings screen
            composable(FlashCardScreen.Settings.route) {
                SettingsScreen(navController)
            }
        }
    }
}
