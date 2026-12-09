package com.mandiri.features.detail.model

import com.mandiri.core.movie.domain.model.MovieFullDetail

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val movieFullDetail: MovieFullDetail) : DetailUiState
    data class Error(val message: String) : DetailUiState
}