package com.example.igorM

import android.os.Build
import android.os.Bundle
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.igorM.data.model.Article
import com.example.igorM.databinding.ActivityDetailBinding
import java.text.SimpleDateFormat
import java.util.Locale

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private val outputFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val article = intent.getParcelableExtra("ARTICLE", Article::class.java) ?: run {
            finish()
            return
        }

        binding.apply {
            btnBack.setOnClickListener { finish() }

            tvTitle.text = article.title
            tvDescription.text = article.description ?: "No description"
            tvSource.text = article.source.name
            tvContent.text = article.content ?: "Content not available"
            val date = dateFormat.parse(article.publishedAt)
            tvDate.text = date?.let { outputFormat.format(it) } ?: article.publishedAt

            Glide.with(this@DetailActivity)
                .load(article.urlToImage)
                .placeholder(R.drawable.default_news_image)
                .error(R.drawable.default_news_image)
                .transition(DrawableTransitionOptions.withCrossFade(300))
                .centerCrop()
                .into(ivImage)
        }
    }
}