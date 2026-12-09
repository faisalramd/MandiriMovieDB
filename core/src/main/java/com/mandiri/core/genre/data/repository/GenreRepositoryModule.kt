package com.mandiri.core.genre.data.repository

import com.mandiri.core.genre.data.source.GenreApi
import com.mandiri.core.genre.domain.repository.GenreRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class GenreRepositoryModule {

    @Binds
    abstract fun bindGenreRepository(impl: GenreRepositoryImpl): GenreRepository

    companion object {
        @Provides
        @Singleton
        fun provideGenreApi(retrofit: Retrofit): GenreApi =
            retrofit.create(GenreApi::class.java)
    }
}