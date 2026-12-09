package com.mandiri.features.detail.model

import com.mandiri.core.genre.domain.model.Genre

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val genres: List<Genre>) : DetailUiState
    data class Error(val message: String) : DetailUiState
}