package com.example.newsandhistory.ui.theme.screens.historicaldetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsandhistory.dataclasses.LocItem
import com.example.newsandhistory.repositories.HistoricalRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


@HiltViewModel(assistedFactory = HistoricalDetailsViewModel.Factory::class)
class HistoricalDetailsViewModel @AssistedInject constructor(
    @Assisted private val itemUrl: String,
    private val repository: HistoricalRepository
) : ViewModel()  {

    var historyItem: LocItem? = null
    private val _uiState = MutableStateFlow<HistoricalDetailsState>(HistoricalDetailsState.Loading)
    val uiState: StateFlow<HistoricalDetailsState> = _uiState

    init {
        viewModelScope.launch {
            val item = repository.getItemByUrl(itemUrl)
            historyItem = item
            if (item != null) {
                _uiState.value = HistoricalDetailsState.Success(item)
            } else {
                _uiState.value = HistoricalDetailsState.Error(Exception("Item not found"))
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(itemUrl: String): HistoricalDetailsViewModel
    }
}
