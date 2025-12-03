package com.musicapi.models
import kotlinx.serialization.Serializable
@Serializable
data class UpdateTrackRequest(
    val title: String? = null,
    val duration: Int? = null,
    val albumId: String? = null
)