package com.example.composeapplication.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.composeapplication.presentation.screens.components.EmptyContent
import com.example.composeapplication.presentation.screens.components.ProgressIndicator

@Composable
fun FavoritesScreen(
    viewModel: FavouritesViewModel = hiltViewModel(),
    onItemClick: (String, String) -> Unit,
) {
    val state by viewModel.state.collectAsState()
    val items by state.favourites.collectAsState(emptyList())

    when (state.isLoading) {
        true -> ProgressIndicator()
        false -> if (items.isEmpty()) {
            EmptyContent()
        } else {
            ItemsContent(
                onItemClick = { title, desc ->
                    onItemClick(title, desc)
                },
                items = items,
                shouldShowFavIcon = false,
            )
        }
    }

}