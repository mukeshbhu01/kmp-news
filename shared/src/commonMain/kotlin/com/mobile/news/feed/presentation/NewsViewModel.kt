package com.mobile.news.feed.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NewsViewModel() : ViewModel() {

    private val _uiState: MutableStateFlow<NewsUiState> = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    internal fun fetchLatestNews() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }


        }
    }
}

data class NewsUiState(
    val isLoading: Boolean = false,
    val shouldShowError: Boolean = false
)