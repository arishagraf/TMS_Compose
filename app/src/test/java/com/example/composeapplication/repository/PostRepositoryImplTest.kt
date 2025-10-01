package com.example.composeapplication.repository

import app.cash.turbine.test
import com.example.composeapplication.data.ApiService
import com.example.composeapplication.data.PostEntity
import com.example.composeapplication.data.PostRepositoryImpl
import com.example.composeapplication.data.PostsDAO
import com.example.composeapplication.domain.model.Post
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.any
import org.mockito.kotlin.doNothing
import org.mockito.kotlin.eq
import org.mockito.kotlin.never
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class PostRepositoryImplTest {

    private val apiService: ApiService = Mockito.mock()
    private val postsDAO: PostsDAO = Mockito.mock()
    private lateinit var sut: PostRepositoryImpl

    private val post = Post(
        userId = 1,
        isFavourite = false,
        id = "id",
        title = "title",
        body = "body"
    )
    private val postList = listOf(post)

    @Before
    fun setup() {
        sut = PostRepositoryImpl(apiService = apiService, postsDAO = postsDAO)
    }

    @Test
    fun `postRepositoryImpl calls getPostsFromApi`() = runTest {
        whenever(apiService.fetchPosts()).thenReturn(postList)
        whenever(postsDAO.getPostsSize()).thenReturn(0)

        sut.getPostsFromApi()

        verify(apiService, times(1)).fetchPosts()
        verify(postsDAO, times(1)).getPostsSize()
        verify(postsDAO, times(1)).insertAll(
            listOf(
                PostEntity(
                    id = post.id,
                    userId = post.userId,
                    title = post.title,
                    body = post.body,
                    isFavourite = post.isFavourite
                )
            )
        )
    }

    @Test
    fun `postRepositoryImpl not calls getPostsFromApi`() = runTest {
        whenever(apiService.fetchPosts()).thenReturn(postList)
        whenever(postsDAO.getPostsSize()).thenReturn(1)

        sut.getPostsFromApi()

        verify(apiService, never()).fetchPosts()
        verify(postsDAO, times(1)).getPostsSize()
        verify(postsDAO, never()).insertAll(any())
    }

    @Test
    fun `postRepositoryImpl calls updateFavouritePostDB`() = runTest {
        doNothing().whenever(postsDAO).updateFavouriteEntity(post.id, post.isFavourite)

        sut.updateFavouritePost(post.id, isFavourite = post.isFavourite)

        verify(postsDAO, times(1)).updateFavouriteEntity(post.id, post.isFavourite)
    }

    @Test
    fun `postRepositoryImpl calls getFavouritePosts`() = runTest {
        val flowEntity = flowOf(
            listOf(
                PostEntity(
                    id = post.id,
                    userId = post.userId,
                    title = post.title,
                    body = post.body,
                    isFavourite = post.isFavourite
                )
            )
        )

        whenever(postsDAO.getFavourites()).thenReturn(flowEntity)

        val flowResult = sut.getFavouritePosts()

        flowResult.test {
            val result = awaitItem() //take only one emit
            assertEquals("id", result.get(0).id)
            assertFalse(result.get(0).isFavourite == true)
            cancelAndIgnoreRemainingEvents() // cancel when received / stop test
        }
    }

    @Test
    fun `postRepositoryImpl calls getPostsFromDatabase`() = runTest {
        val flowEntity = flowOf(
            listOf(
                PostEntity(
                    id = post.id,
                    userId = post.userId,
                    title = post.title,
                    body = post.body,
                    isFavourite = post.isFavourite
                )
            )
        )

        whenever(postsDAO.getAllEntities()).thenReturn(flowEntity)

        val flowResult = sut.getPostsFromDatabase()

        flowResult.test {
            val result = awaitItem() //take only one emit
            assertEquals("id", result.get(0).id)
            assertFalse(result.get(0).isFavourite == true)
            cancelAndIgnoreRemainingEvents() // cancel when received / stop test
        }
    }
}