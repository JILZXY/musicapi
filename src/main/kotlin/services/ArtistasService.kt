package com.musicapi.services

import com.musicapi.models.ArtistaDTO
import com.musicapi.models.CreateArtistaRequest
import com.musicapi.models.UpdateArtistaRequest
import com.musicapi.repositories.ArtistasRepository

class ArtistasService(private val repository: ArtistasRepository = ArtistasRepository()) {

    fun createArtista(request: CreateArtistaRequest): ArtistaDTO {
        if (request.name.isBlank()) {
            throw IllegalArgumentException("El nombre del artista no puede estar vacío")
        }
        return repository.create(request)
    }

    fun getAllArtistas(): List<ArtistaDTO> = repository.findAll()

    fun getArtistaById(id: String): ArtistaDTO {
        return repository.findById(id)
            ?: throw NoSuchElementException("Artista con ID $id no encontrado")
    }

    fun updateArtista(id: String, request: UpdateArtistaRequest): ArtistaDTO {
        return repository.update(id, request)
            ?: throw NoSuchElementException("Artista con ID $id no encontrado")
    }

    fun deleteArtista(id: String): Boolean {
        if (!repository.delete(id)) {
            throw NoSuchElementException("Artista con ID $id no encontrado")
        }
        return true
    }
}