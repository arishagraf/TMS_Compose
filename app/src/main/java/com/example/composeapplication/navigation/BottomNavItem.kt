package com.example.composeapplication.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val name: String,
    val route: String,
    val icon: ImageVector,
)

val bottomBarItems = listOf(
    BottomNavItem(name = "Home", route = "home", Icons.Default.Home),
    BottomNavItem(name = "Favorites", route = "favorites", Icons.Default.Star),
    BottomNavItem(name = "Map", route = "map", Icons.Default.LocationOn)
)