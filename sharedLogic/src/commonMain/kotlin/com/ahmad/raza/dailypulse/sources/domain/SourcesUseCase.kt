package com.ahmad.raza.dailypulse.sources.domain

import com.ahmad.raza.dailypulse.sources.data.SourceRaw
import com.ahmad.raza.dailypulse.sources.data.SourcesRepository

class SourcesUseCase(
    private val repository: SourcesRepository
) {
    suspend fun getSources(): List<Source> {
        val sourceRaw = repository.getAllSources()
        return mapSources(sourceRaw)
    }

    private fun mapSources(sourcesRaw: List<SourceRaw>): List<Source> = sourcesRaw.map { raw ->
        Source(
            raw.id,
            raw.name,
            raw.description,
            mapOrigin(raw),
        )
    }

    private fun mapOrigin(raw: SourceRaw) = "${raw.country} - ${raw.language}"
}