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
import com.example.project.ui.*
import ui.AddEditCardScreen
import ui.AddEditDeckScreen
import ui.DeckDetailScreen
import  ui.DeckViewModel
import ui.HomeScreen
import ui.QuizModeScreen
import ui.SettingsScreen
import ui.StartScreen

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
            composable(FlashCardScreen.Start.route) { StartScreen(navController) }
            composable(FlashCardScreen.Home.route) { HomeScreen(navController, deckViewModel) }
            composable("deckDetail/{deckTitle}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                DeckDetailScreen(navController, deckTitle, deckViewModel)
            }
            composable(FlashCardScreen.AddEditDeck.route) { AddEditDeckScreen(navController) }
            composable("addEditCard/{deckTitle}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                AddEditCardScreen(navController, deckTitle, deckViewModel)
            }
            composable(FlashCardScreen.QuizMode.route) { QuizModeScreen(navController) }
            composable(FlashCardScreen.Settings.route) { SettingsScreen(navController) }
        }
    }
}
