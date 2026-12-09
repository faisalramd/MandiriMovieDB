package com.mandiri.features.discovery.model

import com.mandiri.core.discovery.domain.model.DiscoverMovie

sealed interface DiscoveryUiState {
    data class Loading(val movies: List<DiscoverMovie>) : DiscoveryUiState
    data class Success(val movies: List<DiscoverMovie>) : DiscoveryUiState
    data class Error(val message: String) : DiscoveryUiState
}