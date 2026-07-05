package com.example.newsandhistory.ui.theme.screens.historical

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsandhistory.repositories.HistoricalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoricalViewModel @Inject constructor(
    private val repository: HistoricalRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<HistoricalState>(HistoricalState.Initial)
    val uiState: StateFlow<HistoricalState> = _uiState.asStateFlow()

    fun search(query: String) {
        if (query.isBlank()) return

        _uiState.value = HistoricalState.Loading
        viewModelScope.launch {
            try {
                repository.search(query)
                repository.searchResults.collect { results ->
                    _uiState.value = HistoricalState.Success(results)
                }
            } catch (e: Exception) {
                _uiState.value = HistoricalState.Error(e)
            }
        }
    }
}
