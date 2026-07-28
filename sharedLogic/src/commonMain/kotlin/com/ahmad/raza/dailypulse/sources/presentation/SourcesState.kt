package com.ahmad.raza.dailypulse.sources.presentation

import com.ahmad.raza.dailypulse.sources.domain.Source

data class SourcesState(
    val sources: List<Source> = listOf(),
    val loading: Boolean = false,
    val error: String? = null
)
