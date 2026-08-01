package com.example.newsandhistory


import com.example.newsandhistory.dataclasses.LocSearchResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface HistoricalSearch {

    // Base URL will be "https://www.loc.gov/"
    @GET("search/")
    suspend fun searchItems(
        @Query("q") query: String,             // E.g., "Abraham Lincoln"
        @Query("fo") format: String = "json",  // Forces JSON response
        @Query("c") count: Int = 25            // Number of results per page
    ): Response<LocSearchResponse>
}