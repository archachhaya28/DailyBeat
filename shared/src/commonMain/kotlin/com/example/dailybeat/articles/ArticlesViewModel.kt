package com.example.dailybeat.articles

import com.example.dailybeat.BaseViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class ArticlesViewModel: BaseViewModel() {

    // when the ui is instanciate article view model it is going to subscribe to the articles state flow
    // this is observable state between UI and viewmodel
    private val _articlesState: MutableStateFlow<ArticlesState> = MutableStateFlow(ArticlesState(loading = true))

    // this is public state that is exposed to UI
    val articlesState: StateFlow<ArticlesState> get() = _articlesState

    private val useCase: ArticlesUseCase

    // going to call getArticles() when the viewmodel is initialized
    init {
        val httpClient = HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
        }

        val service = ArticlesService(httpClient)
        useCase = ArticlesUseCase(service)
        getArticles()
    }

    // this fun is going to return articles
    private fun getArticles() {
        scope.launch {
            val fetchArticles = useCase.getArticles()
            _articlesState.emit(ArticlesState(articles = fetchArticles))
        }
    }
}