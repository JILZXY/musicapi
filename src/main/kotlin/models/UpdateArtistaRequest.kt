package com.musicapi.models
import kotlinx.serialization.Serializable
@Serializable
data class UpdateArtistaRequest(
    val name: String? = null,
    val genre: String? = null
)