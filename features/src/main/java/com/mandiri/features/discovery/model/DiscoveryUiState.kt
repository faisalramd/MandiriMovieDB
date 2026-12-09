package com.mandiri.features.discovery.model

import com.mandiri.core.genre.domain.model.Genre

sealed interface DiscoveryUiState {
    data object Loading : DiscoveryUiState
    data class Success(val genres: List<Genre>) : DiscoveryUiState
    data class Error(val message: String) : DiscoveryUiState
}