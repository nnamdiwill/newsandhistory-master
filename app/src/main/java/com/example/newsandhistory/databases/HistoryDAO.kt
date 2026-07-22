package com.example.newsandhistory.databases

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.newsandhistory.dataclasses.LocItem
import com.example.newsandhistory.dataclasses.LocPagination
import com.example.newsandhistory.dataclasses.LocSearchResponse

@Dao
interface HistoryDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistoricalEntry(historicalData: LocSearchResponse)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistoricalItem(historicalDataItem: LocItem)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistoricalPage(historicalDataPage: LocPagination)

    @Query("SELECT * FROM locsearchreponse")
    suspend fun getAllHistoricalEntries(): List<LocSearchResponse>

    @Query("SELECT * FROM locitem WHERE title = :title")
    suspend fun findHistoricalEntryByTitle(title: String): LocItem?

    @Query("SELECT * FROM locpagination")
    suspend fun getAllHistoricalPages(): List<LocPagination>

    @Query("SELECT * FROM locitem")
    suspend fun getAllHistoricalItems(): List<LocItem>

    @Query("DELETE FROM locsearchreponse")
    suspend fun deleteHistoricalEntries()

    @Query("DELETE FROM locitem")
    suspend fun deleteHistoricalItems()

    @Query("DELETE FROM locpagination")
    suspend fun deleteHistoricalPages()

    @Query("SELECT * FROM locitem WHERE itemUrl = :url")
    suspend fun findHistoricalEntryByURL(url: String): LocItem?

    @Query("SELECT * FROM locitem WHERE id = :id")
    suspend fun findHistoricalEntryByID(id: String): LocItem?

    @Query("SELECT * FROM locpagination WHERE `current` = :current")
    suspend fun findHistoricalEntryByPage(current: String): LocPagination?

    @Query("SELECT * FROM locpagination WHERE next = :next")
    suspend fun findHistoricalEntryByNextPage(next: String): LocPagination?

    @Query("SELECT * FROM locpagination WHERE previous = :previous")
    suspend fun findHistoricalEntryByPreviousPage(previous: String): LocPagination?

    @Query("SELECT * FROM locpagination WHERE total = :total")
    suspend fun findHistoricalEntryByTotal(total: Int): LocPagination?
}
