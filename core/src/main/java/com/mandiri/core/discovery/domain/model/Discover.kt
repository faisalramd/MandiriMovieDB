package com.mandiri.core.discovery.domain.model

data class DiscoverMovie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterUrl: String?,
    val backdropUrl: String?,
    val rating: Double,
    val releaseDate: String
)

data class DiscoverPage(
    val page: Int,
    val totalPages: Int,
    val movies: List<DiscoverMovie>
) {
    val hasNext: Boolean get() = page < totalPages
}