package com.example.composeapplication.usecase

import com.example.composeapplication.domain.GetPostsFromApiUseCase
import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.domain.repository.PostRepository
import com.example.composeapplication.domain.usecases.GetPostsFromDBUseCase
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class GetPostsFromApiUseCaseTest {

    private val postRepository: PostRepository = Mockito.mock()
    private lateinit var sut: GetPostsFromApiUseCase

    @Before
    fun setup() {
        sut = GetPostsFromApiUseCase(postRepository)
    }

    @Test
    fun `getPostsFromApiUseCase calls getPostsFromApi`() = runTest {
        whenever(postRepository.getPostsFromApi()).thenReturn(Unit)

        //WHEN
        sut.invoke()

        verify(postRepository, times(1)).getPostsFromApi()
    }
}