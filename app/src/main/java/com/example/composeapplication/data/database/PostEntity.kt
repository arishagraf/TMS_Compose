package com.example.composeapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey(autoGenerate = false) val id: String,
    val userId: Int,
    val title: String,
    val body: String,
    val isFavourite: Boolean,
)