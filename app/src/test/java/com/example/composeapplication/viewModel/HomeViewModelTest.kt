package com.example.composeapplication.viewModel

import app.cash.turbine.test
import com.example.composeapplication.domain.GetPostsFromApiUseCase
import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.domain.usecases.GetPostsFromDBUseCase
import com.example.composeapplication.domain.usecases.UpdateFavouritePostUseCase
import com.example.composeapplication.presentation.screens.HomeViewModel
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
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher(TestCoroutineScheduler())
    private val getPostsFromApiUseCase: GetPostsFromApiUseCase = Mockito.mock()
    private val updateFavouritePostUseCase: UpdateFavouritePostUseCase = Mockito.mock()
    private val getPostsFromDBUseCase: GetPostsFromDBUseCase = Mockito.mock()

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
        val viewModel = HomeViewModel(
            getPostsFromApiUseCase,
            updateFavouritePostUseCase,
            getPostsFromDBUseCase
        )

        viewModel.state.test {
            val result = awaitItem()
            assertTrue(result.isLoading)
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `getPostsFromApi calls getPostsFromApiUseCase`() = runTest(testDispatcher) {
        val viewModel = HomeViewModel(
            getPostsFromApiUseCase,
            updateFavouritePostUseCase,
            getPostsFromDBUseCase
        )

        whenever(getPostsFromApiUseCase.invoke()).thenReturn(Unit)

        viewModel.getPostsFromApi()

        testDispatcher.scheduler.advanceUntilIdle()

        verify(getPostsFromApiUseCase, times(1)).invoke()
    }

    @Test
    fun `getPostsFromDataBase calls getPostsFromDBUseCase`() = runTest(testDispatcher) {
        val viewModel = HomeViewModel(
            getPostsFromApiUseCase,
            updateFavouritePostUseCase,
            getPostsFromDBUseCase
        )

        whenever(getPostsFromDBUseCase.invoke()).thenReturn(flowOf(emptyList()))

        viewModel.getPostsFromDataBase()

        testDispatcher.scheduler.advanceUntilIdle()

        verify(getPostsFromDBUseCase, times(1)).invoke()
    }

    @Test
    fun `onFavouriteItemClick calls updateFavouritePostUseCase`() = runTest(testDispatcher) {
        val viewModel = HomeViewModel(
            getPostsFromApiUseCase,
            updateFavouritePostUseCase,
            getPostsFromDBUseCase
        )

        val post = Post(
            id = "id",
            userId = 1,
            title = "title",
            body = "body",
            isFavourite = false
        )
        whenever(updateFavouritePostUseCase.invoke(post)).thenReturn(Unit)

        viewModel.onFavouriteItemClick(post)

        testDispatcher.scheduler.advanceUntilIdle()

        verify(updateFavouritePostUseCase, times(1)).invoke(post)
    }
}