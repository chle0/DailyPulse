package com.ahmad.raza.dailypulse.sources.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class SourcesService(private val httpClient: HttpClient) {
    private val apiKey = "4914c4a446a3495d9914823dd946ac67"

    suspend fun fetchSources(): List<SourceRaw> {
        val response: SourcesResponse =
            httpClient.get("https://newsapi.org/v2/top-headlines/sources?apiKey=$apiKey")
                .body()
        return response.sources
    }
}