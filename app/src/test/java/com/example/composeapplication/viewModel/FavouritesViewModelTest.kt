package com.example.composeapplication.viewModel

import app.cash.turbine.test
import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.domain.usecases.GetFavouritePostsUseCase
import com.example.composeapplication.presentation.screens.FavouritesViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class FavouritesViewModelTest {

    private val testDispatcher = StandardTestDispatcher(TestCoroutineScheduler())
    private val getFavouritePostsUseCase: GetFavouritePostsUseCase = Mockito.mock()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is loading`() = runTest(testDispatcher) {
        whenever(getFavouritePostsUseCase.invoke()).thenReturn(flowOf(emptyList()))

        val viewModel = FavouritesViewModel(getFavouritePostsUseCase)

        viewModel.state.test {
            val result = awaitItem()
            assertTrue(result.isLoading)
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `test state is not loading and has posts`() = runTest(testDispatcher) {
        val postList = listOf(
            Post(
                userId = 1,
                id = "id",
                isFavourite = false,
                title = "title",
                body = "body"
            )
        )
        val expectedResult = flowOf(postList)
        whenever(getFavouritePostsUseCase.invoke()).thenReturn(expectedResult)

        val viewModel = FavouritesViewModel(getFavouritePostsUseCase)

        testDispatcher.scheduler.advanceUntilIdle() //to force viewmodelscope to finish

        viewModel.state.test {
            val result = awaitItem()

            result.favourites.test { //second one because its second flow inside state flow
                val favResult = awaitItem()
                assertEquals(favResult, postList)
                cancelAndConsumeRemainingEvents()
            }
            cancelAndConsumeRemainingEvents()
        }
    }
}