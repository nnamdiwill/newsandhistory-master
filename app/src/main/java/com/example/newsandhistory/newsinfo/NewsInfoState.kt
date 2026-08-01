package com.example.newsandhistory.newsinfo

import com.example.newsandhistory.dataclasses.CurrentNews

sealed class NewsInfoState {
    data class Loading(val counter: Int = 0) : NewsInfoState()
    data class Success(val newsLinks: List<CurrentNews>) : NewsInfoState()
    data class Error(val error: Throwable) : NewsInfoState()
}
