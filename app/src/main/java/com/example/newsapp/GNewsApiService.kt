package com.example.newsapp

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface GNewsApiService {
    @GET("top-headlines")
    fun getTopHeadlines(
        @Query("category") category: String? = null,
        @Query("lang") lang: String = "en",
        @Query("country") country: String = "us",
        @Query("apikey") apiKey: String
    ): Call<NewsResponse>
}

