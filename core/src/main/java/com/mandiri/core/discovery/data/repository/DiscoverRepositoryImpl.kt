package com.mandiri.core.discovery.data.repository

import com.mandiri.core.discovery.data.mapper.toDomain
import com.mandiri.core.discovery.data.source.DiscoverApi
import com.mandiri.core.discovery.domain.model.DiscoverPage
import com.mandiri.core.discovery.domain.repository.DiscoverRepository
import javax.inject.Inject

class DiscoverRepositoryImpl @Inject constructor(
    private val api: DiscoverApi
) : DiscoverRepository {

    override suspend fun getMoviesByGenre(genreId: Int, page: Int): Result<DiscoverPage> =
        runCatching { api.discoverMovies(genreId = genreId, page = page).toDomain() }
}