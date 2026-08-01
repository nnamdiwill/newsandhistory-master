package com.example.newsandhistory.databases

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.newsandhistory.dataclasses.CurrentNews
import kotlinx.coroutines.flow.Flow


@Dao
interface NewsDAO{

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(currentNews: CurrentNews)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNewsList(news: List<CurrentNews>)

    @Query("SELECT * FROM currentnews WHERE author = :author")
    suspend fun findHeadLineByAuthorName(author: String): CurrentNews?

    @Query("SELECT * FROM currentnews")
    suspend fun getAllNewsHeadLines(): List<CurrentNews>

    @Query("SELECT * FROM currentnews")
    fun getAllNewsHeadLinesFlow(): Flow<List<CurrentNews>>

    @Delete
    suspend fun deleteNewsHeadLine(currentNews: CurrentNews)

    @Query("DELETE FROM currentnews")
    suspend fun deleteCurrentNews()

    @Transaction
    suspend fun refreshNews(news: List<CurrentNews>) {
        deleteCurrentNews()
        insertNewsList(news)
    }

}

