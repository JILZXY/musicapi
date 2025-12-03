package com.musicapi.models
import kotlinx.serialization.Serializable
@Serializable
data class AlbumDTO(
    val id: String,
    val title: String,
    val releaseYear: Int?,
    val artistId: String,
    val createdAt: String,
    val updatedAt: String
)