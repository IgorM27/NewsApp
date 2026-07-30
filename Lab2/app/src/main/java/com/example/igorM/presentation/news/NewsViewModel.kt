package com.example.igorM.presentation.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.igorM.data.model.Article
import com.example.igorM.domain.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.ceil

@HiltViewModel
class NewsViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    var currentPage = 1
    private var totalPages = 1
    private val _newsState = MutableStateFlow<NewsState>(NewsState.Loading)
    val newsState = _newsState.asStateFlow()

    fun loadPage(page: Int) {
        currentPage = page.coerceIn(1, totalPages)
        viewModelScope.launch {
            try {
                _newsState.value = NewsState.Loading
                val response = repository.getTopHeadlines(
                    page = currentPage
                )
                totalPages = ceil(response.totalResults.toDouble() / 20).toInt()
                _newsState.value = NewsState.Success(
                    articles = response.articles,
                    currentPage = currentPage,
                    totalPages = totalPages
                )
            } catch (e: Exception) {
                _newsState.value = NewsState.Error(e.message ?: "Unknown error")
            }
        }
    }
}

sealed class NewsState {
    object Loading : NewsState()
    data class Success(
        val articles: List<Article>,
        val currentPage: Int,
        val totalPages: Int
    ) : NewsState()
    data class Error(val message: String) : NewsState()
}