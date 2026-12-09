package com.mandiri.core.genre.domain.repository

import com.mandiri.core.genre.domain.model.Genre


interface GenreRepository {
    suspend fun getGenres(): Result<List<Genre>>
}