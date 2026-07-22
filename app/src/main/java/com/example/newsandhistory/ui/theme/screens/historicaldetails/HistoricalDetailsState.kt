package com.example.newsandhistory.ui.theme.screens.historicaldetails

import com.example.newsandhistory.dataclasses.LocItem

sealed class HistoricalDetailsState {

    data object Loading : HistoricalDetailsState()
    data class Success(val item: LocItem) : HistoricalDetailsState()
    data class Error(val error: Throwable) : HistoricalDetailsState()
}
