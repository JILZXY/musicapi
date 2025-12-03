package com.musicapi.repositories

import com.musicapi.database.Tracks
import com.musicapi.models.CreateTrackRequest
import com.musicapi.models.TrackDTO
import com.musicapi.models.UpdateTrackRequest
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.update
import java.time.Instant
import java.util.UUID

class TracksRepository {

    fun create(request: CreateTrackRequest): TrackDTO = transaction {
        val newId = UUID.randomUUID()
        Tracks.insert {
            it[id] = newId
            it[title] = request.title
            it[duration] = request.duration
            it[albumId] = UUID.fromString(request.albumId)
            it[createdAt] = Instant.now()
            it[updatedAt] = Instant.now()
        }

        findById(newId.toString())!!
    }

    fun findAll(): List<TrackDTO> = transaction {
        Tracks.selectAll().map { toTrackDTO(it) }
    }

    fun findById(id: String): TrackDTO? = transaction {
        Tracks.selectAll()
            .where{ Tracks.id eq UUID.fromString(id) }
            .map { toTrackDTO(it) }
            .singleOrNull()
    }

    fun update(id: String, request: UpdateTrackRequest): TrackDTO? = transaction {
        val uuid = UUID.fromString(id)

        Tracks.update({ Tracks.id eq uuid }) {
            request.title?.let { title -> it[Tracks.title] = title }
            request.duration?.let { duration -> it[Tracks.duration] = duration }
            request.albumId?.let { albumId -> it[Tracks.albumId] = UUID.fromString(albumId) }
            it[updatedAt] = Instant.now()
        }

        findById(id)
    }

    fun delete(id: String): Boolean = transaction {
        Tracks.deleteWhere { Tracks.id eq UUID.fromString(id) } > 0
    }

    private fun toTrackDTO(row: ResultRow) = TrackDTO(
        id = row[Tracks.id].toString(),
        title = row[Tracks.title],
        duration = row[Tracks.duration],
        albumId = row[Tracks.albumId].toString(),
        createdAt = row[Tracks.createdAt].toString(),
        updatedAt = row[Tracks.updatedAt].toString()
    )
}
