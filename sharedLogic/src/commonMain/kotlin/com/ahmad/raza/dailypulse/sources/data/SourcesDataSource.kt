package com.ahmad.raza.dailypulse.sources.data

import ahmad.raza.dailypulse.db.DailyPulseDatabase

class SourcesDataSource(private val database: DailyPulseDatabase?) {

    fun getAllSources(): List<SourceRaw> =
        database?.dailyPulseDatabaseQueries?.selectAllSources(::mapSource)?.executeAsList()
            ?: emptyList()

    private fun mapSource(
        id: String, name: String, description: String, language: String, country: String
    ): SourceRaw {
        return SourceRaw(
            id, name, description, language, country
        )
    }

    fun clearSources() = database?.dailyPulseDatabaseQueries?.removeAllSources()

    internal fun createSources(sources: List<SourceRaw>) {
        database?.dailyPulseDatabaseQueries?.transaction {
            sources.forEach { source ->
                insertSource(source)
            }
        }
    }

    private fun insertSource(source: SourceRaw) {
        database?.dailyPulseDatabaseQueries?.insertSources(
            id = source.id,
            name = source.name,
            description = source.description,
            language = source.language,
            country = source.country
        )
    }
}