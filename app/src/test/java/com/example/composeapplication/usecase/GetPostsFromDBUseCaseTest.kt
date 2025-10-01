package com.example.composeapplication.usecase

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

class GetPostsFromDBUseCaseTest {

    private val postRepository: PostRepository = Mockito.mock()
    private lateinit var sut: GetPostsFromDBUseCase

    @Before
    fun setup() {
        sut = GetPostsFromDBUseCase(postRepository)
    }

    @Test
    fun `getPostsFromDBUseCase calls getPostsFromDatabase`() = runTest {
        //GIVEN
        val expectedList = listOf(
            Post(
                userId = 1,
                id = "1",
                title = "title",
                body = "body",
                isFavourite = false
            )
        )
        val expectedFlowResult = flowOf(expectedList)

        whenever(postRepository.getPostsFromDatabase()).thenReturn(expectedFlowResult)

        //WHEN
        val result = sut.invoke()

        //THEN
        assertEquals(expected = expectedFlowResult, actual = result)
        verify(postRepository, times(1)).getPostsFromDatabase()
    }
}