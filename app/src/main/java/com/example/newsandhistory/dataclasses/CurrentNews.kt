package com.example.newsandhistory.dataclasses

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize


@JsonClass(generateAdapter = true)
@Parcelize
@Entity(tableName = "currentnews")
data class CurrentNews(
    @PrimaryKey
    @Json(name = "url")
    var news: String = "", // URL
    var author : String? = null,
    //var url : String? = null,
    @Json(name = "source")
    var country : String? = null,
    var title:String? = null,
    var description : String? = null,
    var isUpdated: Boolean = false
) : Parcelable {
    @Ignore
    var newsHeadline: String = news.firstOrNull()?.toString() ?: "Try again"
    @Ignore
    var writer = author ?: "Unknown Author"
    @Ignore
    var territory = country ?: "Unknown Country"

}

data class CurrentNewsWrapper(var news:List<CurrentNews>)

@JsonClass(generateAdapter = true)
data class NewsResponse(
    val data: List<CurrentNews>
)
