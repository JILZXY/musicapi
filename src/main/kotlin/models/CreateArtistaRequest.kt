package com.models

@Serializable
data class CreateArtistaRequest(
    val name: String,
    val genre: String? = null
)