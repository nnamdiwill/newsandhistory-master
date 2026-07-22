package com.example.newsandhistory.repositories

import com.example.newsandhistory.dataclasses.LocItem
import kotlinx.coroutines.flow.Flow

interface HistoricalRepository {
    val searchResults: Flow<List<LocItem>>
    suspend fun search(query: String)
    suspend fun getItemByUrl(url: String): LocItem?
}
