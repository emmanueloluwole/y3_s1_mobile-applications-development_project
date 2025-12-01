package com.example.project

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.project.ui.AddEditCardScreen
import com.example.project.ui.AddEditDeckScreen
import com.example.project.ui.DeckDetailScreen
import com.example.project.ui.DeckViewModel
import com.example.project.ui.HomeScreen
import com.example.project.ui.QuizModeScreen
import com.example.project.ui.SettingsScreen
import com.example.project.ui.StartScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashCardApp(navController: NavHostController = rememberNavController()) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: FlashCardScreen.Start.route
    val currentScreen = FlashCardScreen.values().find { currentRoute.startsWith(it.route) } ?: FlashCardScreen.Start
    val deckViewModel: DeckViewModel = viewModel()

    Scaffold(
        topBar = {
            MediumTopAppBar(
                title = { Text(currentScreen.name) },
                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = FlashCardScreen.Start.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Start screen
            composable(FlashCardScreen.Start.route) { StartScreen(navController) }

            // Home screen with deck list
            composable(FlashCardScreen.Home.route) { HomeScreen(navController, deckViewModel) }

            // Deck detail screen
            composable("deckDetail/{deckTitle}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                DeckDetailScreen(navController, deckTitle, deckViewModel)
            }

            // Add/Edit deck screen
            composable(FlashCardScreen.AddEditDeck.route) { AddEditDeckScreen(navController) }

            // Add/Edit card screen with optional front/back args for editing
            composable("addEditCard/{deckTitle}?front={front}&back={back}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                val frontArg = backStackEntry.arguments?.getString("front")
                val backArg = backStackEntry.arguments?.getString("back")
                AddEditCardScreen(navController, deckTitle, deckViewModel, frontArg, backArg)
            }

            // Quiz mode
            composable(FlashCardScreen.QuizMode.route) { QuizModeScreen(navController) }

            // Settings
            composable(FlashCardScreen.Settings.route) { SettingsScreen(navController) }
        }
    }
}
