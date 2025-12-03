package com.models

import kotlinx.serialization.Serializable

@Serializable
data class CreateTrackRequest(
    val title: String,
    val duration: Int,
    val albumId: String
)