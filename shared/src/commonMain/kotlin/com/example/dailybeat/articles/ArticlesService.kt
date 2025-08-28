package com.example.dailybeat.articles

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ArticlesService(private val httpClient: HttpClient) {

    private val country = "us"
    private val category = "business"
    private val apikey = "026ab00fa18e4c39a9b3c750b902f367"

    suspend fun fetchArticles(): List<ArticleRow> {
        val response: ArticlesResponse =
            httpClient.get("https://newsapi.org/v2/top-headlines?country=$country&category=$category&apiKey=$apikey")
                .body()
        return response.articles
    }
}