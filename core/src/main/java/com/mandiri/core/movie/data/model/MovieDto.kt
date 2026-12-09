package com.mandiri.core.movie.data.model

import com.google.gson.annotations.SerializedName

data class MovieDetailDto(
    val id: Int,
    val title: String?,
    val tagline: String?,
    val overview: String?,
    val runtime: Int?,
    val genres: List<MovieGenreDto>?,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("vote_average") val voteAverage: Double?,
    @SerializedName("vote_count") val voteCount: Int?,
    @SerializedName("release_date") val releaseDate: String?
)

data class MovieGenreDto(val id: Int, val name: String)

data class ReviewResponse(
    val id: Int,
    val page: Int,
    val results: List<MovieReviewDto>,
    @SerializedName("total_pages") val totalPages: Int,
    @SerializedName("total_results") val totalResults: Int
)

data class MovieReviewDto(
    val id: String,
    val author: String?,
    val content: String?,
    val url: String?,
    @SerializedName("created_at") val createdAt: String?,
    @SerializedName("author_details") val authorDetails: AuthorDetailsDto?
)

data class AuthorDetailsDto(
    val name: String?,
    val username: String?,
    val rating: Double?
)

data class VideoResponse(val id: Int, val results: List<MovieVideoDto>)

data class MovieVideoDto(
    val key: String?,
    val name: String?,
    val site: String?,
    val type: String?,
    val official: Boolean?
)