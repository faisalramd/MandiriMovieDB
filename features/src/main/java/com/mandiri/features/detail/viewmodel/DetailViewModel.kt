package com.mandiri.features.detail.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.mandiri.core.movie.domain.usecase.GetMovieDetailUseCase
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
    private val getDetails: GetMovieDetailUseCase
) : ViewModel() {

    private val movieId = savedStateHandle.toRoute<Detail>().movieId
    private val _state = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val state: StateFlow<DetailUiState> = _state.asStateFlow()

    init {
        loadMovieDetail()
    }

    fun loadMovieDetail() {
        viewModelScope.launch {
            _state.value = DetailUiState.Loading
            getDetails(movieId)
                .onSuccess {
                    _state.value = DetailUiState.Success(it)
                }
                .onFailure { _state.value = DetailUiState.Error(it.message ?: "Something went wrong") }
        }
    }
}