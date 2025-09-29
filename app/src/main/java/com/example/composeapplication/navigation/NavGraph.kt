package com.example.composeapplication.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composeapplication.presentation.screens.FavoritesDetailScreen
import com.example.composeapplication.presentation.screens.FavoritesScreen
import com.example.composeapplication.presentation.screens.HomeScreen
import com.example.composeapplication.presentation.screens.MapScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding),
        ) {
            composable("home") {
                HomeScreen(
                    onMoveButtonClick = {
                        navController.navigate("favorites")
                    }
                )
            }
            composable("favorites") {
                FavoritesScreen(
                    onItemClick = { title, desc ->
                        navController.navigate("favorite_details/$title/$desc")
                    }
                )
            }
            composable("favorite_details/{title}/{desc}") { stackEntry ->
                val title = stackEntry.arguments?.getString("title")
                val desc = stackEntry.arguments?.getString("desc")

                FavoritesDetailScreen(
                    title = title ?: "",
                    description = desc ?: "",
                    onMoveBackClick = {
                        navController.popBackStack()
                    }
                )
            }
            composable("map") {
                MapScreen()
            }
        }
    }
}