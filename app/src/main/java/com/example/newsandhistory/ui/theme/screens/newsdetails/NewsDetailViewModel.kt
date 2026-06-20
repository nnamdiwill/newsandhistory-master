package com.example.newsandhistory.ui.theme.screens.newsdetails

import androidx.lifecycle.ViewModel
import com.example.newsandhistory.dataclasses.CurrentNews
import com.example.newsandhistory.repositories.NewsRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel(assistedFactory = NewsDetailViewModel.Factory::class)
class NewsDetailViewModel @AssistedInject constructor(
    @Assisted private val newsId: Int,
    private val repository: NewsRepository
) : ViewModel()  {

    var news: CurrentNews? = null
    //   private val _uptimeCounter = MutableStateFlow(0)
    private val _uiState = MutableStateFlow<NewsDetailsState>(NewsDetailsState.Loading)

    val uiState: StateFlow<NewsDetailsState> = _uiState

    init {

        _uiState.value = NewsDetailsState.Success(repository.getNewsStory(newsId))
        news = repository.getNewsStory(newsId)

    }

    @AssistedFactory
    interface Factory {
        fun create(newsId: Int): NewsDetailViewModel
    }


}