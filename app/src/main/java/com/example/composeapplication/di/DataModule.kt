package com.example.composeapplication.di

import com.example.composeapplication.data.PostRepositoryImpl
import com.example.composeapplication.domain.repository.PostRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    abstract fun bindItemsRepository(itemsRepositoryImpl: PostRepositoryImpl): PostRepository
}