package com.services

import com.models.CreateTrackRequest
import com.models.TrackDTO
import com.models.UpdateTrackRequest
import com.repositories.TracksRepository

class TracksService(private val repository: TracksRepository = TracksRepository()) {

    fun createTrack(request: CreateTrackRequest): TrackDTO {
        if (request.title.isBlank()) {
            throw IllegalArgumentException("El título del track no puede estar vacío")
        }
        if (request.duration <= 0) {
            throw IllegalArgumentException("La duración debe ser mayor a 0")
        }
        return repository.create(request)
    }

    fun getAllTracks(): List<TrackDTO> = repository.findAll()

    fun getTrackById(id: String): TrackDTO {
        return repository.findById(id)
            ?: throw NoSuchElementException("Track con ID $id no encontrado")
    }

    fun updateTrack(id: String, request: UpdateTrackRequest): TrackDTO {
        return repository.update(id, request)
            ?: throw NoSuchElementException("Track con ID $id no encontrado")
    }

    fun deleteTrack(id: String): Boolean {
        if (!repository.delete(id)) {
            throw NoSuchElementException("Track con ID $id no encontrado")
        }
        return true
    }
}