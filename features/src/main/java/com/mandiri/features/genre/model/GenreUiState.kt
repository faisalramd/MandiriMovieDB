package com.mandiri.features.genre.model

import com.mandiri.core.genre.domain.model.Genre

sealed interface GenreUiState {
    data object Loading : GenreUiState
    data class Success(val genres: List<Genre>) : GenreUiState
    data class Error(val message: String) : GenreUiState
}