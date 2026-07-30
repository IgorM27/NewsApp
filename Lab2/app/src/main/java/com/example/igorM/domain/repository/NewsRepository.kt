package com.example.igorM.domain.repository

import com.example.igorM.data.model.NewsResponse

interface NewsRepository {
    suspend fun getTopHeadlines(page: Int): NewsResponse
} 