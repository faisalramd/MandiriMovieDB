package com.mandiri.core.movie.domain.repository

import com.mandiri.core.movie.domain.model.MovieDetail
import com.mandiri.core.movie.domain.model.ReviewPage

interface MovieRepository {
    suspend fun getMovieDetail(movieId: Int): Result<MovieDetail>
    suspend fun getReviews(movieId: Int, page: Int): Result<ReviewPage>
    suspend fun getTrailerKey(movieId: Int): Result<String?>
}