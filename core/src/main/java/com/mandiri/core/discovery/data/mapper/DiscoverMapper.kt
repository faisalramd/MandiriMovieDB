package com.mandiri.core.discovery.data.mapper

import com.mandiri.core.discovery.data.model.DiscoverMovieDto
import com.mandiri.core.discovery.data.model.DiscoverResponse
import com.mandiri.core.discovery.domain.model.DiscoverMovie
import com.mandiri.core.discovery.domain.model.DiscoverPage

private const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/"

fun DiscoverMovieDto.toDomain() = DiscoverMovie(
    id = id,
    title = title.orEmpty(),
    overview = overview.orEmpty(),
    posterUrl = posterPath?.let { "${IMAGE_BASE_URL}w342$it" },
    backdropUrl = backdropPath?.let { "${IMAGE_BASE_URL}w780$it" },
    rating = voteAverage ?: 0.0,
    releaseDate = releaseDate.orEmpty()
)

fun DiscoverResponse.toDomain() = DiscoverPage(
    page = page,
    totalPages = totalPages,
    movies = results.map { it.toDomain() }
)