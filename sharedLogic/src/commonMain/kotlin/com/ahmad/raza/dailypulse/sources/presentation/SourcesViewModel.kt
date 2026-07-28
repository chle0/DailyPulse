package com.ahmad.raza.dailypulse.sources.presentation

import com.ahmad.raza.dailypulse.BaseViewModel
import com.ahmad.raza.dailypulse.sources.domain.SourcesUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SourcesViewModel(
    private val useCase: SourcesUseCase
) : BaseViewModel() {

    private val _sourceState: MutableStateFlow<SourcesState> =
        MutableStateFlow(SourcesState(loading = true))
    val sourcesState: StateFlow<SourcesState>
        get() = _sourceState
    private var observingJob: Job? = null

    // Concrete-typed getter so Swift can read the current value
    fun currentState(): SourcesState = _sourceState.value

    // Callback bridge so Swift can "collect" the flow
    fun observeSources(onState: (SourcesState) -> Unit) {
        observingJob?.cancel()
        observingJob = scope.launch {
            sourcesState.collect { onState(it) }
        }
    }

    fun stopObserving() {
        observingJob?.cancel()
        observingJob = null
    }

    init {
        getSources()
    }

    fun getSources() {
        scope.launch {
            val fetchedSources = useCase.getSources()
            _sourceState.emit(SourcesState(sources = fetchedSources))
        }
    }
}