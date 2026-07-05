package com.example.newsandhistory.dataclasses

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass


// Top-level response object
@JsonClass(generateAdapter = true)
data class LocSearchResponse(
    @Json(name = "pagination")
    val pagination: LocPagination?,

    @Json(name = "results")
    val results: List<LocItem>?
)

// Pagination details to load more pages
@JsonClass(generateAdapter = true)
data class LocPagination(
    @Json(name = "current")
    val current: Int?,

    @Json(name = "next")
    val next: String?,

    @Json(name = "previous")
    val previous: String?,

    @Json(name = "total")
    val total: Int?
)

// The individual item in the search results
@JsonClass(generateAdapter = true)
data class LocItem(
    @Json(name = "id")
    val id: String?,

    @Json(name = "title")
    val title: String?,

    @Json(name = "url")
    val itemUrl: String?,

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