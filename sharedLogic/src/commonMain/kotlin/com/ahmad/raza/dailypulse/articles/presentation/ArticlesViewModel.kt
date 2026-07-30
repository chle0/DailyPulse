package com.ahmad.raza.dailypulse.articles.presentation

import com.ahmad.raza.dailypulse.BaseViewModel
import com.ahmad.raza.dailypulse.articles.domain.ArticlesUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class ArticlesViewModel(
    private val articlesUseCase: ArticlesUseCase
) : BaseViewModel() {

    private val _articlesState: MutableStateFlow<ArticlesState> =
        MutableStateFlow(ArticlesState(loading = true))
    val articlesState: StateFlow<ArticlesState>
        get() = _articlesState

    private val _navigation =
        MutableSharedFlow<ArticlesNavigationEffect>()

    val navigation =
        _navigation.asSharedFlow()

    fun onSourcesClicked() {

        scope.launch {
            _navigation.emit(
                ArticlesNavigationEffect.OpenSources
            )
        }
    }

    fun onAboutClicked() {

        scope.launch {
            _navigation.emit(
                ArticlesNavigationEffect.OpenAboutDevice
            )
        }
    }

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

    fun refresh() {
        scope.launch {

            _articlesState.emit(
                _articlesState.value.copy(isRefreshing = true)
            )

            try {
                val articles = articlesUseCase.getArticles(true)

                _articlesState.emit(
                    ArticlesState(
                        newsArticles = articles,
                        isRefreshing = false
                    )
                )
            } catch (e: Exception) {

                _articlesState.emit(
                    _articlesState.value.copy(
                        isRefreshing = false,
                        error = e.message
                    )
                )
            }
        }
    }

    init {
        getArticles()
    }

    fun getArticles(forceFetch: Boolean = false) {
        scope.launch {
            val fetchedArticles = articlesUseCase.getArticles(forceFetch)
            _articlesState.emit(ArticlesState(newsArticles = fetchedArticles))
        }
    }
}