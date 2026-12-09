package com.mandiri.core.movie.domain.usecase

import com.mandiri.core.movie.domain.model.MovieFullDetail
import com.mandiri.core.movie.domain.model.ReviewPage
import com.mandiri.core.movie.domain.repository.MovieRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movieId: Int): Result<MovieFullDetail> = coroutineScope {
        val detail = async { repository.getMovieDetail(movieId) }
        val reviews = async { repository.getReviews(movieId, 1) }
        val trailer = async { repository.getTrailerKey(movieId) }

        detail.await().map { d ->
            MovieFullDetail(
                detail = d,
                reviews = reviews.await().getOrDefault(ReviewPage.EMPTY),
                trailerKey = trailer.await().getOrNull()
            )
        }
    }
}

class GetMovieReviewsUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movieId: Int, page: Int): Result<ReviewPage> =
        repository.getReviews(movieId, page)
}