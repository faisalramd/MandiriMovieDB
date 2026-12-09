package com.mandiri.core.discovery.data.repository

import com.mandiri.core.discovery.data.source.DiscoverApi
import com.mandiri.core.discovery.domain.repository.DiscoverRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DiscoverRepositoryModule {

    @Binds
    abstract fun bindDiscoverRepository(impl: DiscoverRepositoryImpl): DiscoverRepository

    companion object {
        @Provides
        @Singleton
        fun provideDiscoverApi(retrofit: Retrofit): DiscoverApi =
            retrofit.create(DiscoverApi::class.java)
    }
}