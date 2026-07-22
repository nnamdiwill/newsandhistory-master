package com.example.newsandhistory.databases

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.newsandhistory.dataclasses.CurrentNews
import com.example.newsandhistory.dataclasses.LocItem
import com.example.newsandhistory.dataclasses.LocPagination
import com.example.newsandhistory.dataclasses.LocSearchResponse


private const val DATABASE_NAME = "currentnews_database"
private const val DATABASE_VERSION = 2

@Database(
    entities = [
        CurrentNews::class,
        LocSearchResponse::class,
        LocPagination::class,
        LocItem::class
    ],
    version = DATABASE_VERSION,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class CurrentDatabase : RoomDatabase() {
    abstract fun newsDao(): NewsDAO
    abstract fun historyDao(): HistoryDAO

    companion object {
        fun buildDatabase(context: Context) = Room.databaseBuilder(
            context,
            CurrentDatabase::class.java,
            DATABASE_NAME
        ).fallbackToDestructiveMigration().build()
    }
}







