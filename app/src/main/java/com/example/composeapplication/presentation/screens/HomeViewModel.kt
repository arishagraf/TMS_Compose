package com.example.composeapplication.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composeapplication.domain.GetPostsFromApiUseCase
import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.domain.usecases.GetPostsFromDBUseCase
import com.example.composeapplication.domain.usecases.UpdateFavouritePostUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

//MVI in Compose
data class HomeState(
    val isLoading: Boolean,
    val list: Flow<List<Post>> = flowOf(),
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPostsFromApiUseCase: GetPostsFromApiUseCase,
    private val updateFavouritePostUseCase: UpdateFavouritePostUseCase,
    private val getPostsFromDBUseCase: GetPostsFromDBUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState(isLoading = true))
    val state: StateFlow<HomeState> = _state

    fun getPostsFromApi() {
        viewModelScope.launch {
            getPostsFromApiUseCase.invoke()
        }
    }

    fun getPostsFromDataBase() {
        viewModelScope.launch {
            getPostsFromDatabase()
        }
    }

    private fun getPostsFromDatabase() {
        viewModelScope.launch {
            val items = getPostsFromDBUseCase.invoke()
            _state.update { it.copy(list = items, isLoading = false) }
        }
    }

    fun onFavouriteItemClick(post: Post) {
        viewModelScope.launch {
            updateFavouritePostUseCase.invoke(post)
        }
    }
}