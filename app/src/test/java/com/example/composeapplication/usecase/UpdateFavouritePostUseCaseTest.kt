package com.example.composeapplication.usecase

import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.domain.repository.PostRepository
import com.example.composeapplication.domain.usecases.GetFavouritePostsUseCase
import com.example.composeapplication.domain.usecases.UpdateFavouritePostUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class UpdateFavouritePostUseCaseTest {

    private val postRepository: PostRepository = Mockito.mock()
    private lateinit var sut: UpdateFavouritePostUseCase

    @Before
    fun setup() {
        sut = UpdateFavouritePostUseCase(postRepository)
    }

    @Test
    fun `updateFavouritePostUseCase calls updateFavouritePost`() = runTest {
        whenever(postRepository.updateFavouritePost("1", isFavourite = true)).thenReturn(Unit)

        sut.invoke(
            Post(
                userId = 1,
                id = "1",
                title = "title",
                body = "body",
                isFavourite = false
            )
        )

        verify(postRepository, times(1)).updateFavouritePost(
            postId = "1", isFavourite = true
        )
    }
}