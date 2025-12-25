package com.example.newsapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var newsAdapter: NewsAdapter
    private val newsList = mutableListOf<Article>()
    private val apiKey = "86ea1805a72315d110faa09581564aca"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerViewNews)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Setup adapter with item click listener
        newsAdapter = NewsAdapter(newsList) { article ->
            val intent = Intent(this, NewsDetailActivity::class.java)
            intent.putExtra("title", article.title)
            intent.putExtra("description", article.description)
            intent.putExtra("image", article.image)
            startActivity(intent)
        }

        recyclerView.adapter = newsAdapter

        // Fetch default news
        fetchNews("general")

        // Category button listeners
        findViewById<Button>(R.id.btnAll).setOnClickListener { fetchNews("general") }
        findViewById<Button>(R.id.btnTech).setOnClickListener { fetchNews("technology") }
        findViewById<Button>(R.id.btnSports).setOnClickListener { fetchNews("sports") }
        findViewById<Button>(R.id.btnBusiness).setOnClickListener { fetchNews("business") }
        findViewById<Button>(R.id.btnHealth).setOnClickListener { fetchNews("health") }
    }

    private fun fetchNews(category: String) {
        // 🔗 API call
        val call = RetrofitInstance.api.getTopHeadlines(category = category, apiKey = apiKey)

        call.enqueue(object : Callback<NewsResponse> {
            override fun onResponse(call: Call<NewsResponse>, response: Response<NewsResponse>) {
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.articles.isNotEmpty()) {
                        newsList.clear()
                        newsList.addAll(body.articles)
                        newsAdapter.notifyDataSetChanged()
                    } else {
                        Toast.makeText(this@MainActivity, "No news found!", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Response failed: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
