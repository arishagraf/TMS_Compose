package com.example.composeapplication.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PostsDAO {

    @Query("SELECT * FROM posts")
    fun getAllEntities(): Flow<List<PostEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(entities: List<PostEntity>)

    @Query("UPDATE posts SET isFavourite = :isFavourite WHERE id = :postId")
    fun updateFavouriteEntity(postId: String, isFavourite: Boolean)

    @Update
    fun updateEntity(entity: PostEntity)

    @Query("SELECT * FROM posts WHERE isFavourite = 1")
    fun getFavourites(): Flow<List<PostEntity>>

    @Query("DELETE FROM posts WHERE id = :id")
    fun deleteEntity(id: String)

    @Query("SELECT COUNT(*) FROM posts")
    fun getPostsSize(): Int
}