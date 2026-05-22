package com.example.furnitureworkshop.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

sealed class Screen(val title: String, val icon: ImageVector) {
    object Projects : Screen("Projets", Icons.Default.Home)
    object Materials : Screen("Matériaux", Icons.Default.Inventory2)
    object Tasks : Screen("Tâches", Icons.Default.Task)
    object Tools : Screen("Outils", Icons.Default.Build)
    object Clients : Screen("Clients", Icons.Default.People)
}

@Composable
fun BottomNavigationBar(
    currentScreen: Screen,
    onNavigateToScreen: (Screen) -> Unit
) {
    NavigationBar {
        Screen.values().forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = screen.title) },
                label = { Text(screen.title) },
                selected = currentScreen == screen,
                onClick = { onNavigateToScreen(screen) }
            )
        }
    }
}
