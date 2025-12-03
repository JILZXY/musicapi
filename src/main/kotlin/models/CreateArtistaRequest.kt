package com.musicapi.models
import kotlinx.serialization.Serializable
@Serializable
data class CreateArtistaRequest(
    val name: String,
    val genre: String? = null
)