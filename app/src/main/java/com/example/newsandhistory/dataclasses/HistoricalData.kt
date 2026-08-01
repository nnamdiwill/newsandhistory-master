package com.example.newsandhistory.dataclasses

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass


// Top-level response object
@Entity(tableName = "locsearchreponse")
@JsonClass(generateAdapter = true)
data class LocSearchResponse(
    @PrimaryKey(autoGenerate = true)
    val responseId: Long = 0,

    @Json(name = "pagination")
    val pagination: LocPagination?,

    @Json(name = "results")
    val results: List<LocItem>?
)

// Pagination details to load more pages
@Entity(tableName = "locpagination")
@JsonClass(generateAdapter = true)
data class LocPagination(
    @PrimaryKey
    @Json(name = "current")
    val current: String,

    @Json(name = "next")
    val next: String?,

    @Json(name = "previous")
    val previous: String?,

    @Json(name = "total")
    val total: Int?
)

// The individual item in the search results
@Entity(tableName = "locitem")
@JsonClass(generateAdapter = true)
data class LocItem(
    @PrimaryKey
    @Json(name = "url")
    val itemUrl: String,

    @Json(name = "id")
    val id: String?,

    @Json(name = "title")
    val title: String?,

    // Often returns as a list of strings (thumbnails/images)
    @Json(name = "image_url")
    val imageUrls: List<String>?,

    @Json(name = "description")
    val description: List<String>?,

    @Json(name = "subject")
    val subjects: List<String>?,

    @Json(name = "date")
    val date: String?
)