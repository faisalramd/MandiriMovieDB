package com.mandiri.features.discovery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mandiri.core.genre.domain.usecase.GetGenresUseCase
import com.mandiri.features.genre.model.GenreUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DiscoveryViewModel @Inject constructor(
    private val getGenres: GetGenresUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<GenreUiState>(GenreUiState.Loading)
    val state: StateFlow<GenreUiState> = _state.asStateFlow()

    init {
        loadGenres()
    }

    fun loadGenres() {
        viewModelScope.launch {
            _state.value = GenreUiState.Loading
            getGenres()
                .onSuccess { _state.value = GenreUiState.Success(it) }
                .onFailure { _state.value = GenreUiState.Error(it.message ?: "Something went wrong") }
        }
    }
}