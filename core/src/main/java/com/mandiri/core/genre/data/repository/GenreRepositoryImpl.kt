package com.mandiri.core.genre.data.repository

import com.mandiri.core.genre.data.mapper.toDomain
import com.mandiri.core.genre.data.source.GenreApi
import com.mandiri.core.genre.domain.model.Genre
import com.mandiri.core.genre.domain.repository.GenreRepository
import javax.inject.Inject


class GenreRepositoryImpl @Inject constructor(
    private val api: GenreApi
) : GenreRepository {

    override suspend fun getGenres(): Result<List<Genre>> = runCatching {
        api.getMovieGenres().toDomain()
    }
}