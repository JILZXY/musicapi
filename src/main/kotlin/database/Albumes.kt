package com.musicapi.database
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.timestamp
object Albumes : Table("albumes") {
    val id = uuid("id")
    val title = varchar("title", 150)
    val releaseYear = integer("release_year").nullable()
    val artistId = uuid("artist_id")
    val createdAt = timestamp("created_at")
    val updatedAt = timestamp("updated_at")

    override val primaryKey = PrimaryKey(id)
}