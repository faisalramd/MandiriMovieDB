package com.mandiri.core.movie.domain.model

data class MovieDetail(
    val id: Int,
    val title: String,
    val tagline: String,
    val overview: String,
    val runtime: Int,
    val genres: List<String>,
    val posterUrl: String?,
    val backdropUrl: String?,
    val rating: Double,
    val voteCount: Int,
    val releaseDate: String
)

data class MovieReview(
    val id: String,
    val author: String,
    val content: String,
    val createdAt: String,
    val rating: Double?
)

data class ReviewPage(
    val page: Int,
    val totalPages: Int,
    val reviews: List<MovieReview>
) {
    val hasNext: Boolean get() = page < totalPages

    companion object { val EMPTY = ReviewPage(page = 1, totalPages = 1, reviews = emptyList()) }
}

data class MovieFullDetail(
    val detail: MovieDetail,
    val reviews: ReviewPage,
    val trailerKey: String?// YouTube video key, null if none
)