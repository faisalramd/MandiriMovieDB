package com.mandiri.features.discovery.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.mandiri.core.discovery.domain.usecase.GetDiscoverUseCase
import com.mandiri.features.Discovery
import com.mandiri.features.discovery.model.DiscoveryUiState
import com.mandiri.features.genre.model.GenreUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DiscoveryViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getDiscoverMovie: GetDiscoverUseCase
) : ViewModel() {

    private val genreId = savedStateHandle.toRoute<Discovery>().genreId
    private val _state = MutableStateFlow<DiscoveryUiState>(DiscoveryUiState.Loading(emptyList()))
    val state: StateFlow<DiscoveryUiState> = _state.asStateFlow()

    private var pageNumber = 1
    private var endReached = false

    init {
        loadMovies()
    }

    fun loadMovies() {
        val currentState = _state.value as? DiscoveryUiState.Success
        val currentListData = currentState?.movies.orEmpty()
        viewModelScope.launch {
            _state.value = DiscoveryUiState.Loading(currentListData)
            getDiscoverMovie(genreId, pageNumber)
                .onSuccess {
                    endReached = !it.hasNext
                    _state.value = DiscoveryUiState.Success(
                        movies = (currentListData + it.movies).distinctBy { movie -> movie.id }
                    )
                    pageNumber++
                }
                .onFailure { _state.value = DiscoveryUiState.Error(it.message ?: "Something went wrong") }
        }
    }
}