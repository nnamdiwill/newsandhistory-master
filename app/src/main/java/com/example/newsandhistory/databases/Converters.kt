package com.example.newsandhistory.databases

import androidx.room.TypeConverter
import com.example.newsandhistory.dataclasses.LocItem
import com.example.newsandhistory.dataclasses.LocPagination
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

class Converters {
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()

    @TypeConverter
    fun fromStringList(value: List<String>?): String? {
        val type = Types.newParameterizedType(List::class.java, String::class.java)
        val adapter = moshi.adapter<List<String>>(type)
        return adapter.toJson(value)
    }

    @TypeConverter
    fun toStringList(value: String?): List<String>? {
        if (value == null) return null
        val type = Types.newParameterizedType(List::class.java, String::class.java)
        val adapter = moshi.adapter<List<String>>(type)
        return adapter.fromJson(value)
    }

    @TypeConverter
    fun fromLocItemList(value: List<LocItem>?): String? {
        val type = Types.newParameterizedType(List::class.java, LocItem::class.java)
        val adapter = moshi.adapter<List<LocItem>>(type)
        return adapter.toJson(value)
    }

    @TypeConverter
    fun toLocItemList(value: String?): List<LocItem>? {
        if (value == null) return null
        val type = Types.newParameterizedType(List::class.java, LocItem::class.java)
        val adapter = moshi.adapter<List<LocItem>>(type)
        return adapter.fromJson(value)
    }

    @TypeConverter
    fun fromLocPagination(value: LocPagination?): String? {
        val adapter = moshi.adapter(LocPagination::class.java)
        return adapter.toJson(value)
    }

    @TypeConverter
    fun toLocPagination(value: String?): LocPagination? {
        if (value == null) return null
        val adapter = moshi.adapter(LocPagination::class.java)
        return adapter.fromJson(value)
    }
}
