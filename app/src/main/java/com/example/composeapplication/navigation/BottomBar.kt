package com.example.composeapplication.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun BottomBar(
    navController: NavController
) {
    NavigationBar {
        val currentRoute = currentRoute(navController)
        bottomBarItems.forEach { bottomBarItem ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = bottomBarItem.icon,
                        contentDescription = null,
                    )
                },
                selected = currentRoute == bottomBarItem.route,
                label = {
                    Text(
                        text = bottomBarItem.name
                    )
                },
                onClick = {
                    navController.navigate(bottomBarItem.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}