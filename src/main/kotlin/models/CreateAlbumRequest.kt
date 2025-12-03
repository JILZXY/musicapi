package com.models

@Serializable
data class CreateAlbumRequest(
    val title: String,
    val releaseYear: Int? = null,
    val artistId: String
)