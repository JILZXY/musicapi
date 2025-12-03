package com.musicapi.models
import kotlinx.serialization.Serializable
@Serializable
data class UpdateAlbumRequest(
    val title: String? = null,
    val releaseYear: Int? = null,
    val artistId: String? = null
)