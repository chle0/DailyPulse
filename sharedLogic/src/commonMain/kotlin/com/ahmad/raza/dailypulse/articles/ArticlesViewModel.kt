package com.ahmad.raza.dailypulse.articles

import com.ahmad.raza.dailypulse.BaseViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class ArticlesViewModel : BaseViewModel() {

    private val _articlesState: MutableStateFlow<ArticlesState> =
        MutableStateFlow(ArticlesState(loading = true))

    val articlesState: StateFlow<ArticlesState>
        get() = _articlesState

    private val articlesUseCase: ArticlesUseCase
    private var observingJob: Job? = null

    // Concrete-typed getter so Swift can read the current value
    fun currentState(): ArticlesState = _articlesState.value

    // Callback bridge so Swift can "collect" the flow
    fun observeArticles(onState: (ArticlesState) -> Unit) {
        observingJob?.cancel()
        observingJob = scope.launch {
            articlesState.collect { onState(it) }
        }
    }

    fun stopObserving() {
        observingJob?.cancel()
        observingJob = null
    }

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
        articlesUseCase = ArticlesUseCase(service)
        getArticles()
    }

    private fun getArticles() {
        scope.launch {
            val fetchedArticles = articlesUseCase.getArticles()
            _articlesState.emit(ArticlesState(articles = fetchedArticles))
        }
    }
}