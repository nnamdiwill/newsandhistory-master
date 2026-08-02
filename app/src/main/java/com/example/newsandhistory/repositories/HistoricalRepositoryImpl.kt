package com.example.newsandhistory.repositories

import com.example.newsandhistory.HistoricalSearch
import com.example.newsandhistory.databases.HistoryDAO
import com.example.newsandhistory.dataclasses.LocItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class HistoricalRepositoryImpl @Inject constructor(
    private val service: HistoricalSearch,
    private val dao: HistoryDAO
) : HistoricalRepository {

    private val _searchResults = MutableStateFlow<List<LocItem>>(emptyList())
    override val searchResults: StateFlow<List<LocItem>> = _searchResults.asStateFlow()

    override suspend fun search(query: String) {
        val response = service.searchItems(query)
        if (response.isSuccessful) {
            val results = response.body()?.results ?: emptyList()
            _searchResults.value = results
            
            // Optionally cache results to database for offline viewing later
            withContext(Dispatchers.IO) {
                results.forEach { item ->
                    dao.insertHistoricalItem(item)
                }
            }
        } else {
            throw Exception("Historical search failed: ${response.message()}")
        }
    }

    override suspend fun getItemByUrl(url: String): LocItem? = withContext(Dispatchers.IO) {
        dao.findHistoricalEntryByURL(url)
    }
}
