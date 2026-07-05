package com.example.newsandhistory.di

import com.example.newsandhistory.HistoricalSearch
import com.example.newsandhistory.NewsService
import com.example.newsandhistory.repositories.HistoricalRepository
import com.example.newsandhistory.repositories.HistoricalRepositoryImpl
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class HistoricalModule {


    @Provides
    @Singleton
    fun provideHistoricalService(): HistoricalSearch {
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

        val retrofit = Retrofit.Builder()
            // .baseUrl("https://www.loc.gov/search/?fo=json")
            .baseUrl("https://www.loc.gov/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()

        return retrofit.create(HistoricalSearch::class.java)

    }

    @Provides
    @Singleton
    fun provideHistoricalRepository(service: HistoricalSearch): HistoricalRepository =
        HistoricalRepositoryImpl(service)
}
//        // 2. Suspend function to fetch data
//        suspend fun fetchSearchData(searchQuery: String): List<LocItem> {
//            return withContext(Dispatchers.IO) {
//                try {
//                    val response = api.searchItems(query = searchQuery)
//
//                    if (response.isSuccessful && response.body() != null) {
//                        // Return the list of items (or an empty list if null)
//                        response.body()?.results ?: emptyList()
//                    } else {
//                        // Handle error (e.g., Log or throw custom exception)
//                        emptyList()
//                    }
//                } catch (e: Exception) {
//                    // Handle network errors
//                    e.printStackTrace()
//                    emptyList()
//                }
//            }
//        }
//    }
