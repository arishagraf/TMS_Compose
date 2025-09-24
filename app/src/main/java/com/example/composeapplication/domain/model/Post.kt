package com.example.composeapplication.domain.model

data class Post(
    val userId: Int,
    val id: String,
    val title: String,
    val body: String,
    val isFavourite: Boolean,
)