package com.mandiri.core.movie.data.mapper

import com.mandiri.core.movie.data.model.MovieDetailDto
import com.mandiri.core.movie.data.model.MovieReviewDto
import com.mandiri.core.movie.data.model.ReviewResponse
import com.mandiri.core.movie.data.model.VideoResponse
import com.mandiri.core.movie.domain.model.MovieDetail
import com.mandiri.core.movie.domain.model.MovieReview
import com.mandiri.core.movie.domain.model.ReviewPage

private const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/"

fun MovieDetailDto.toDomain() = MovieDetail(
    id = id,
    title = title.orEmpty(),
    tagline = tagline.orEmpty(),
    overview = overview.orEmpty(),
    runtime = runtime ?: 0,
    genres = genres.orEmpty().map { it.name },
    posterUrl = posterPath?.let { "${IMAGE_BASE_URL}w500$it" },
    backdropUrl = backdropPath?.let { "${IMAGE_BASE_URL}w780$it" },
    rating = voteAverage ?: 0.0,
    voteCount = voteCount ?: 0,
    releaseDate = releaseDate.orEmpty()
)

fun MovieReviewDto.toDomain() = MovieReview(
    id = id,
    author = authorDetails?.name?.takeIf { it.isNotBlank() } ?: author.orEmpty(),
    content = content.orEmpty(),
    createdAt = createdAt.orEmpty(),
    rating = authorDetails?.rating
)

fun ReviewResponse.toDomain() = ReviewPage(
    page = page,
    totalPages = totalPages,
    reviews = results.map { it.toDomain() }
)

fun VideoResponse.toTrailerKey(): String? {
    val trailers = results.filter { it.site == "YouTube" && it.key != null }
    return trailers.firstOrNull()?.key
}