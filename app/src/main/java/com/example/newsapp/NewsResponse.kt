package com.example.newsapp

data class NewsResponse(
    val totalArticles: Int,
    val articles: List<Article>
)
