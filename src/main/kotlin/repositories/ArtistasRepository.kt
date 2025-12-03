package com.musicapi.repositories

import com.musicapi.database.Artistas
import com.musicapi.models.ArtistaDTO
import com.musicapi.models.CreateArtistaRequest
import com.musicapi.models.UpdateArtistaRequest
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.update
import java.time.Instant
import java.util.UUID

class ArtistasRepository {

    fun create(request: CreateArtistaRequest): ArtistaDTO = transaction {
        val newId = UUID.randomUUID()
        Artistas.insert {
            it[id] = newId
            it[name] = request.name
            it[genre] = request.genre
            it[createdAt] = Instant.now()
            it[updatedAt] = Instant.now()
        }

        findById(newId.toString())!!
    }

    fun findAll(): List<ArtistaDTO> = transaction {
        Artistas.selectAll().map { toArtistaDTO(it) }
    }

    fun findById(id: String): ArtistaDTO? = transaction {
        Artistas.selectAll()
            .where{ Artistas.id eq UUID.fromString(id) }
            .map { toArtistaDTO(it) }
            .singleOrNull()
    }

    fun update(id: String, request: UpdateArtistaRequest): ArtistaDTO? = transaction {
        val uuid = UUID.fromString(id)

        Artistas.update({ Artistas.id eq uuid }) {
            request.name?.let { name -> it[Artistas.name] = name }
            request.genre?.let { genre -> it[Artistas.genre] = genre }
            it[updatedAt] = Instant.now()
        }

        findById(id)
    }

    fun delete(id: String): Boolean = transaction {
        Artistas.deleteWhere { Artistas.id eq UUID.fromString(id) } > 0
    }

    private fun toArtistaDTO(row: ResultRow) = ArtistaDTO(
        id = row[Artistas.id].toString(),
        name = row[Artistas.name],
        genre = row[Artistas.genre],
        createdAt = row[Artistas.createdAt].toString(),
        updatedAt = row[Artistas.updatedAt].toString()
    )
}