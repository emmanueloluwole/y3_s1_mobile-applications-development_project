package com.example.project.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController



@Composable
fun SideBar(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(200.dp)
            .background(Color.White)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text("FlashCard App", style = MaterialTheme.typography.titleLarge, color = Color.Black)

        NavigationItem("Home", Icons.Default.Home) {
            navController.navigate("home")
        }
        NavigationItem("Quiz Mode", Icons.Default.Menu) {
            navController.navigate("quizMode")
        }
        NavigationItem("Settings", Icons.Default.Settings) {
            navController.navigate("settings")
        }
    }
}

@Composable
fun NavigationItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.Start
    ) {
        Icon(icon, contentDescription = label, tint = Color.Black)
        Spacer(Modifier.width(12.dp))
        Text(label, color = Color.Black)
    }
}
