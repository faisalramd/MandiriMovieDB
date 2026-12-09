package com.mandiri.core.movie.data.repository

import com.mandiri.core.movie.data.mapper.toDomain
import com.mandiri.core.movie.data.mapper.toTrailerKey
import com.mandiri.core.movie.data.source.MovieApi
import com.mandiri.core.movie.domain.model.MovieDetail
import com.mandiri.core.movie.domain.model.ReviewPage
import com.mandiri.core.movie.domain.repository.MovieRepository
import javax.inject.Inject


class MovieRepositoryImpl @Inject constructor(
    private val api: MovieApi
) : MovieRepository {

    override suspend fun getMovieDetail(movieId: Int): Result<MovieDetail> =
        runCatching { api.getMovieDetail(movieId).toDomain() }

    override suspend fun getReviews(movieId: Int, page: Int): Result<ReviewPage> =
        runCatching { api.getReviews(movieId, page).toDomain() }

    override suspend fun getTrailerKey(movieId: Int): Result<String?> =
        runCatching { api.getVideos(movieId).toTrailerKey() }
}