package com.example.composeapplication.domain.usecases

import com.example.composeapplication.domain.repository.PostRepository
import javax.inject.Inject

class GetFavouritePostsUseCase @Inject constructor(
    private val postRepository: PostRepository
) {

    suspend operator fun invoke() = postRepository.getFavouritePosts()
}