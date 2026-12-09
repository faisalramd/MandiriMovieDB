package com.mandiri.core.discovery.domain.repository

import com.mandiri.core.discovery.domain.model.DiscoverPage

interface DiscoverRepository {
    suspend fun getMoviesByGenre(genreId: Int, page: Int): Result<DiscoverPage>
}