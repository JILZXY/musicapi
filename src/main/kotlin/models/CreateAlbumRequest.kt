package com.musicapi.models
import kotlinx.serialization.Serializable
@Serializable
data class CreateAlbumRequest(
    val title: String,
    val releaseYear: Int? = null,
    val artistId: String
)