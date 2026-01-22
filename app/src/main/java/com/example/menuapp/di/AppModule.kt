package com.example.menuapp.di

import com.example.menuapp.data.remote.ApiService
import com.example.menuapp.data.repository.MenuRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideMenuRepository(
        api: ApiService
    ): MenuRepository {
        return MenuRepository(api)
    }
}