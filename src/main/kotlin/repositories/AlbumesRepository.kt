package com.musicapi.repositories

import com.musicapi.database.Albumes
import com.musicapi.models.AlbumDTO
import com.musicapi.models.CreateAlbumRequest
import com.musicapi.models.UpdateAlbumRequest
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.update
import java.time.Instant
import java.util.UUID

class AlbumesRepository {

    fun create(request: CreateAlbumRequest): AlbumDTO = transaction {
        val newId = UUID.randomUUID()
        Albumes.insert {
            it[id] = newId
            it[title] = request.title
            it[releaseYear] = request.releaseYear
            it[artistId] = UUID.fromString(request.artistId)
            it[createdAt] = Instant.now()
            it[updatedAt] = Instant.now()
        }

        findById(newId.toString())!!
    }

    fun findAll(): List<AlbumDTO> = transaction {
        Albumes.selectAll().map { toAlbumDTO(it) }
    }

    fun findById(id: String): AlbumDTO? = transaction {
        Albumes.selectAll()
            .where { Albumes.id eq UUID.fromString(id) }
            .map { toAlbumDTO(it) }
            .singleOrNull()
    }

    fun update(id: String, request: UpdateAlbumRequest): AlbumDTO? = transaction {
        val uuid = UUID.fromString(id)

        Albumes.update({ Albumes.id eq uuid }) {
            request.title?.let { title -> it[Albumes.title] = title }
            request.releaseYear?.let { year -> it[releaseYear] = year }
            request.artistId?.let { artistId -> it[Albumes.artistId] = UUID.fromString(artistId) }
            it[updatedAt] = Instant.now()
        }

        findById(id)
    }

    fun delete(id: String): Boolean = transaction {
        Albumes.deleteWhere { Albumes.id eq UUID.fromString(id) } > 0
    }

    private fun toAlbumDTO(row: ResultRow) = AlbumDTO(
        id = row[Albumes.id].toString(),
        title = row[Albumes.title],
        releaseYear = row[Albumes.releaseYear],
        artistId = row[Albumes.artistId].toString(),
        createdAt = row[Albumes.createdAt].toString(),
        updatedAt = row[Albumes.updatedAt].toString()
    )
}
