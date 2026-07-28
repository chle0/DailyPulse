package com.ahmad.raza.dailypulse.sources.data

import kotlinx.serialization.Serializable

@Serializable
data class SourcesResponse(
    val status: String,
    val sources: List<SourceRaw>
)

@Serializable
data class SourceRaw(
    val id: String,
    val name: String,
    val description: String,
    val language: String,
    val country: String
)