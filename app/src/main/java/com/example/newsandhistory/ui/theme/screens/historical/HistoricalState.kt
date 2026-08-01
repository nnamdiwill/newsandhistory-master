package com.example.newsandhistory.ui.theme.screens.historical

import com.example.newsandhistory.dataclasses.LocItem

sealed interface HistoricalState {
    data object Initial : HistoricalState
    data object Loading : HistoricalState
    data class Success(val items: List<LocItem>) : HistoricalState
    data class Error(val error: Throwable) : HistoricalState
}
