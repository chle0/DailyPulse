package com.ahmad.raza.dailypulse.sources.data

class SourcesRepository(
    private val sourcesDataSource: SourcesDataSource,
    private val service: SourcesService
) {
    suspend fun getAllSources(): List<SourceRaw> {
        val sourcesDb = sourcesDataSource.getAllSources()
        if (sourcesDb.isEmpty()) {
            sourcesDataSource.clearSources()
            val fetchedSources = service.fetchSources()
            sourcesDataSource.createSources(fetchedSources)
            return fetchedSources
        }
        return sourcesDb
    }
}