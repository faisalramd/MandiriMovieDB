package com.mandiri.core.discovery.domain.usecase

import com.mandiri.core.discovery.domain.model.DiscoverPage
import com.mandiri.core.discovery.domain.repository.DiscoverRepository
import javax.inject.Inject


class GetDiscoverUseCase @Inject constructor(
    private val repository: DiscoverRepository
) {
    suspend operator fun invoke(genreId: Int, page: Int): Result<DiscoverPage> =
        repository.getMoviesByGenre(genreId, page)
}