package com.models

@Serializable
data class UpdateArtistaRequest(
    val name: String? = null,
    val genre: String? = null
)