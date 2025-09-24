package com.example.composeapplication.domain.repository

import com.example.composeapplication.domain.model.Post
import kotlinx.coroutines.flow.Flow

interface PostRepository {

    suspend fun getPostsFromApi()
    suspend fun getPostsFromDatabase() : Flow<List<Post>>
    suspend fun updateFavouritePost(postId: String, isFavourite: Boolean)
    suspend fun getFavouritePosts() : Flow<List<Post>>
}