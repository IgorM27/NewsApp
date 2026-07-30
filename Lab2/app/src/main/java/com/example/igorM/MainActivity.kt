package com.example.igorM

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.igorM.databinding.ActivityMainBinding
import com.example.igorM.presentation.news.NewsAdapter
import com.example.igorM.presentation.news.NewsState
import com.example.igorM.presentation.news.NewsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: NewsAdapter
    private val viewModel: NewsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupPagination()
        observeViewModel()
        viewModel.loadPage(1)
    }

    private fun setupRecyclerView() {
        adapter = NewsAdapter { article ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("ARTICLE", article)
            }
            startActivity(intent)
        }

        binding.rvNews.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupPagination() {
        binding.btnNext.setOnClickListener {
            viewModel.loadPage(viewModel.currentPage + 1)
        }

        binding.btnPrev.setOnClickListener {
            viewModel.loadPage(viewModel.currentPage - 1)
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.newsState.collect { state ->
                when (state) {
                    is NewsState.Loading -> showLoading()
                    is NewsState.Success -> {
                        hideLoading()
                        adapter.submitList(state.articles)
                        updatePagination(state.currentPage, state.totalPages)
                    }
                    is NewsState.Error -> showError(state.message)
                }
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun updatePagination(currentPage: Int, totalPages: Int) {
        binding.tvPageInfo.text = "Page $currentPage of $totalPages"
        binding.btnPrev.isEnabled = currentPage > 1
        binding.btnNext.isEnabled = currentPage < totalPages
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
    }

    private fun hideLoading() {
        binding.progressBar.visibility = View.GONE
    }

    private fun showError(message: String) {
        Toast.makeText(this, "Error: $message", Toast.LENGTH_LONG).show()
        hideLoading()
    }
}