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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.project.ui.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashCardApp(navController: NavHostController = rememberNavController()) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: FlashCardScreen.Start.route

    // ✅ Single shared ViewModel instance
    val deckViewModel: DeckViewModel = viewModel()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    if (currentRoute != FlashCardScreen.Start.route) {
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                },
                navigationIcon = {
                    if (currentRoute != FlashCardScreen.Start.route && currentRoute != FlashCardScreen.Home.route) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
                actions = {
                    if (currentRoute != FlashCardScreen.Start.route) {
                        IconButton(onClick = { navController.navigate("settings") }) {
                            Icon(Icons.Filled.Settings, contentDescription = "Settings")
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
            composable(FlashCardScreen.AddEditDeck.route) {
                AddEditDeckScreen(navController, deckViewModel)
            }
            composable("editDeck/{deckTitle}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                EditDeckScreen(navController, deckTitle, deckViewModel)
            }
            composable("addEditCard/{deckTitle}?front={front}&back={back}") { backStackEntry ->
                val deckTitle = backStackEntry.arguments?.getString("deckTitle") ?: ""
                val frontArg = backStackEntry.arguments?.getString("front")
                val backArg = backStackEntry.arguments?.getString("back")
                AddEditCardScreen(navController, deckTitle, deckViewModel, frontArg, backArg)
            }
            // ✅ FIXED: pass deckViewModel here
            composable(FlashCardScreen.QuizMode.route) {
                QuizModeScreen(navController, deckViewModel)
            }
            composable(FlashCardScreen.Settings.route) { SettingsScreen(navController) }
        }
    }
}
