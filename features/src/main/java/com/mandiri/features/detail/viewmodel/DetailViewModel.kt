package com.mandiri.features.detail.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.mandiri.core.movie.domain.usecase.GetMovieDetailUseCase
import com.mandiri.core.movie.domain.usecase.GetMovieReviewsUseCase
import com.mandiri.features.Detail
import com.mandiri.features.detail.model.DetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getDetails: GetMovieDetailUseCase,
    private val getMovieReviewsUseCase: GetMovieReviewsUseCase
) : ViewModel() {

    private val movieId = savedStateHandle.toRoute<Detail>().movieId
    private val _state = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val state: StateFlow<DetailUiState> = _state.asStateFlow()

    var reviewPage = 1
    private var endReached = false

    init {
        loadMovieDetail()
    }

    fun loadMovieDetail() {
        viewModelScope.launch {
            _state.value = DetailUiState.Loading
            endReached = false
            getDetails(movieId)
                .onSuccess {
                    endReached = !it.reviews.hasNext
                    _state.value = DetailUiState.Success(it)
                }
                .onFailure { _state.value = DetailUiState.Error(it.message ?: "Something went wrong") }
        }
    }

    fun loadNextReview() {
        if (endReached) return
        val currentDetails = (_state.value as? DetailUiState.Success)?.movieFullDetail ?: return
        reviewPage++
        viewModelScope.launch {
            getMovieReviewsUseCase(movieId, reviewPage)
                .onSuccess { reviewPageResult ->
                    endReached = !reviewPageResult.hasNext
                    val combinedReviews = (currentDetails.reviews.reviews + reviewPageResult.reviews)
                        .distinctBy { it.id }
                    _state.value = DetailUiState.Success(
                        currentDetails.copy(
                            reviews = reviewPageResult.copy(reviews = combinedReviews)
                        )
                    )
                }
                .onFailure {
                    // no-op
                }
        }
    }
}