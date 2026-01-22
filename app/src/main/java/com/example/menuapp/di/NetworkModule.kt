package com.example.menuapp.di

import com.example.menuapp.data.remote.ApiService
import com.example.menuapp.data.remote.MenuApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideApiService(): ApiService {
        return MenuApi()
    }
}