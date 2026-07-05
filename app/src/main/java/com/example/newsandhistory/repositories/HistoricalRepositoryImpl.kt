package com.example.newsandhistory.repositories

import com.example.newsandhistory.HistoricalSearch
import com.example.newsandhistory.dataclasses.LocItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

class HistoricalRepositoryImpl @Inject constructor(
    private val service: HistoricalSearch
) : HistoricalRepository {

    private val _searchResults = MutableStateFlow<List<LocItem>>(emptyList())
    override val searchResults: StateFlow<List<LocItem>> = _searchResults.asStateFlow()

    override suspend fun search(query: String) {
        val response = service.searchItems(query)
        if (response.isSuccessful) {
            _searchResults.value = response.body()?.results ?: emptyList()
        } else {
            throw Throwable("Historical search failed: ${response.message()}")
        }
    }
}
