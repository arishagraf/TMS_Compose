package com.example.composeapplication.data

import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.domain.repository.PostRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val postsDAO: PostsDAO,
) : PostRepository {

    override suspend fun getPostsFromApi() {
        return withContext(Dispatchers.IO) {
            if (postsDAO.getPostsSize() <= 0) {
                val postsFromApi = apiService.fetchPosts().orEmpty()
                val postEntity = postsFromApi.map {
                    PostEntity(
                        id = it.id,
                        userId = it.userId,
                        title = it.title,
                        body = it.body,
                        isFavourite = it.isFavourite,
                    )
                }
                postsDAO.insertAll(postEntity)
            }
        }
    }

    override suspend fun getPostsFromDatabase(): Flow<List<Post>> {
        return withContext(Dispatchers.IO) {
            val postFromDb = postsDAO.getAllEntities()
            postFromDb.map {
                it.map {
                    Post(
                        id = it.id,
                        userId = it.userId,
                        title = it.title,
                        body = it.body,
                        isFavourite = it.isFavourite,
                    )
                }
            }
        }
    }

    override suspend fun updateFavouritePost(postId: String, isFavourite: Boolean) {
        withContext(Dispatchers.IO) {
            postsDAO.updateFavouriteEntity(postId = postId, isFavourite = isFavourite)
        }
    }

    override suspend fun getFavouritePosts(): Flow<List<Post>> {
        return withContext(Dispatchers.IO) {
            val postFromDb = postsDAO.getFavourites()
            postFromDb.map {
                it.map {
                    Post(
                        id = it.id,
                        userId = it.userId,
                        title = it.title,
                        body = it.body,
                        isFavourite = it.isFavourite,
                    )
                }
            }
        }
    }
}