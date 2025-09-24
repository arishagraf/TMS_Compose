package com.example.composeapplication.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.domain.usecases.GetFavouritePostsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

//MVI in Compose
data class FavouritesState(
    val isLoading: Boolean,
    val favourites: Flow<List<Post>> = flowOf()
)

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val getFavouritePostsUseCase: GetFavouritePostsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(FavouritesState(isLoading = true))
    val state: StateFlow<FavouritesState> = _state

    init {
        viewModelScope.launch {
            val favourites = getFavouritePostsUseCase.invoke()
            _state.update {
                it.copy(isLoading = false, favourites = favourites)
            }
        }
    }
}