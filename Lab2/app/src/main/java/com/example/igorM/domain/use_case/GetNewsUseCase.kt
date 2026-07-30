package com.example.igorM.domain.use_case

import com.example.igorM.data.model.NewsResponse
import com.example.igorM.domain.repository.NewsRepository
import javax.inject.Inject

class GetNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(page: Int): NewsResponse {
        return repository.getTopHeadlines(page)
    }
}