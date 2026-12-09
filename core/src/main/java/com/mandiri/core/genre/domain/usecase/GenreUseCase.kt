package com.mandiri.core.genre.domain.usecase

import com.mandiri.core.genre.domain.model.Genre
import com.mandiri.core.genre.domain.repository.GenreRepository
import javax.inject.Inject


class GetGenresUseCase @Inject constructor(
    private val repository: GenreRepository
) {
    suspend operator fun invoke(): Result<List<Genre>> = repository.getGenres()
}