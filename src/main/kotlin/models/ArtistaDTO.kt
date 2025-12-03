package com.musicapi.models
import kotlinx.serialization.Serializable
@Serializable
data class ArtistaDTO(
    val id: String,
    val name: String,
    val genre: String?,
    val createdAt: String,
    val updatedAt: String
)