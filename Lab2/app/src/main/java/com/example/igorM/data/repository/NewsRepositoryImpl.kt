package com.example.igorM.data.repository

import com.example.igorM.BuildConfig
import com.example.igorM.data.api.NewsApi
import com.example.igorM.data.model.NewsResponse
import com.example.igorM.domain.repository.NewsRepository
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val api: NewsApi
) : NewsRepository {

    override suspend fun getTopHeadlines(page: Int): NewsResponse {
        return api.getTopHeadlines(
            apiKey =  BuildConfig.NEWS_API_KEY,
            page = page
        )
    }
}