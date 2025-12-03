package com.musicapi.services

import com.musicapi.models.AlbumDTO
import com.musicapi.models.CreateAlbumRequest
import com.musicapi.models.UpdateAlbumRequest
import com.musicapi.repositories.AlbumesRepository

class AlbumesService(private val repository: AlbumesRepository = AlbumesRepository()) {

    fun createAlbum(request: CreateAlbumRequest): AlbumDTO {
        if (request.title.isBlank()) {
            throw IllegalArgumentException("El título del álbum no puede estar vacío")
        }
        return repository.create(request)
    }

    fun getAllAlbumes(): List<AlbumDTO> = repository.findAll()

    fun getAlbumById(id: String): AlbumDTO {
        return repository.findById(id)
            ?: throw NoSuchElementException("Álbum con ID $id no encontrado")
    }

    fun updateAlbum(id: String, request: UpdateAlbumRequest): AlbumDTO {
        return repository.update(id, request)
            ?: throw NoSuchElementException("Álbum con ID $id no encontrado")
    }

    fun deleteAlbum(id: String): Boolean {
        if (!repository.delete(id)) {
            throw NoSuchElementException("Álbum con ID $id no encontrado")
        }
        return true
    }
}