package com.example.dailybeat.articles

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.math.abs

class ArticlesUseCase(private val articlesService: ArticlesService) {

    suspend fun getArticles(): List<Article> {
        val articleRow = articlesService.fetchArticles()
        return mapArticles(articleRow)

    }

    private fun mapArticles(articleRow: List<ArticleRow>): List<Article> = articleRow.map { row ->
        Article(
            title = row.title,
            description = row.description ?: "Click to find out more",
            date = getDaysAgoString(row.date),
            imageUrl = row.imageUrl ?: ""
        )
    }

    private fun getDaysAgoString(date: String): String {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        val days = today.daysUntil(
            Instant.parse(date).toLocalDateTime(TimeZone.currentSystemDefault()).date
        )
        val result = when {
            abs(days) > 1 -> "${abs(days)} days ago"
            abs(days) == 1 -> "yesterday"
            else -> "today"
        }
        return result
    }
}