package com.example.newsandhistory.repositories

import com.example.newsandhistory.NewsService
import com.example.newsandhistory.databases.NewsDAO
import com.example.newsandhistory.dataclasses.CurrentNews
import com.example.newsandhistory.prefs.NewsPrefs
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val service: NewsService,
    private val dao: NewsDAO,
    private val prefs: NewsPrefs,
) : NewsRepository {

    private val _updates = MutableStateFlow(setOf<String>())
    private val repositoryScope = CoroutineScope(Dispatchers.IO)
    private val _remoteNews = MutableStateFlow<List<CurrentNews>>(emptyList())

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    override val currentNews: Flow<List<CurrentNews>> = prefs.getLocalStorageEnabled()
        .flatMapLatest { enabled ->
            if (enabled) {
                dao.getAllNewsHeadLinesFlow()
            } else {
                _remoteNews
            }
        }
        .combine(_updates) { news, updates ->
            news.map { it.copy(isUpdated = updates.contains(it.news)) }
        }

    private var _cachedNews = emptyList<CurrentNews>()

    init {
        repositoryScope.launch {
            currentNews.collect {
                _cachedNews = it
            }
        }
    }

    override suspend fun fetchNews() {
        withContext(Dispatchers.IO) {
            try {
                val newsResponse = service.getCurrentNews()
                if (newsResponse.isSuccessful) {
                    val newsList = newsResponse.body()?.data ?: emptyList()
                    val localStorageEnabled = prefs.getLocalStorageEnabled().first()

                    if (localStorageEnabled) {
                        dao.refreshNews(newsList)
                    } else {
                        _remoteNews.value = newsList
                    }
                } else {
                    throw Throwable("Request failed: ${newsResponse.message()}")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                throw Throwable("Request failed: ${e.message}")
            }
        }
    }

    override fun getNewsStory(index: Int): CurrentNews? =
        _cachedNews.getOrNull(index)

    override suspend fun breakingNews(currentNews: CurrentNews) {
        val currentUpdates = _updates.value
        if (currentUpdates.contains(currentNews.news)) {
            _updates.value = currentUpdates - currentNews.news
        } else {
            _updates.value = currentUpdates + currentNews.news
        }
    }
}
