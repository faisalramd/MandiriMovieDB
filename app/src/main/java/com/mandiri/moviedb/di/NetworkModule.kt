package com.mandiri.moviedb.di

import com.mandiri.core.MovieModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideDummyObject(): MovieModel {
        return MovieModel()
    }

}