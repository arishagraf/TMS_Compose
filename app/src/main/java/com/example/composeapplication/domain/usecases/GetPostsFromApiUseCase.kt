package com.example.composeapplication.domain

import com.example.composeapplication.domain.repository.PostRepository
import javax.inject.Inject

class GetPostsFromApiUseCase @Inject constructor(
    private val postRepository: PostRepository
) {

    suspend operator fun invoke() = postRepository.getPostsFromApi()
}