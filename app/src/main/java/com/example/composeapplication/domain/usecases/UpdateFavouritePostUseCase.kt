package com.example.composeapplication.domain.usecases

import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.domain.repository.PostRepository
import javax.inject.Inject

class UpdateFavouritePostUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    suspend operator fun invoke(post: Post) {
        postRepository.updateFavouritePost(
            postId = post.id,
            isFavourite = !post.isFavourite
        )
    }
}