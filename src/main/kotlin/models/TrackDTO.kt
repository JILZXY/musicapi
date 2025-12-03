package com.musicapi.models
import kotlinx.serialization.Serializable
@Serializable
data class TrackDTO(
    val id: String,
    val title: String,
    val duration: Int,
    val albumId: String,
    val createdAt: String,
    val updatedAt: String
)