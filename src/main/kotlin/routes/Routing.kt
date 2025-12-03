package com.musicapi.routes

import com.musicapi.models.CreateAlbumRequest
import com.musicapi.models.CreateArtistaRequest
import com.musicapi.models.CreateTrackRequest
import com.musicapi.models.UpdateAlbumRequest
import com.musicapi.models.UpdateArtistaRequest
import com.musicapi.models.UpdateTrackRequest
import com.musicapi.services.AlbumesService
import com.musicapi.services.ArtistasService
import com.musicapi.services.TracksService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val artistasService = ArtistasService()
    val albumesService = AlbumesService()
    val tracksService = TracksService()

    routing {
        route("/api") {

            // RUTAS ARTISTAS
            route("/artistas") {
                // Crear artista
                post {
                    try {
                        val request = call.receive<CreateArtistaRequest>()
                        val artista = artistasService.createArtista(request)
                        call.respond(HttpStatusCode.Created, artista)
                    } catch (e: IllegalArgumentException) {
                        call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Listar todos los artistas
                get {
                    try {
                        val artistas = artistasService.getAllArtistas()
                        call.respond(HttpStatusCode.OK, artistas)
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Obtener artista por ID
                get("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@get call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        val artista = artistasService.getArtistaById(id)
                        call.respond(HttpStatusCode.OK, artista)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Actualizar artista
                put("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@put call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        val request = call.receive<UpdateArtistaRequest>()
                        val artista = artistasService.updateArtista(id, request)
                        call.respond(HttpStatusCode.OK, artista)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Eliminar artista
                delete("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@delete call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        artistasService.deleteArtista(id)
                        call.respond(HttpStatusCode.NoContent)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }
            }

            // RUTAS ALBUMES
            route("/albumes") {
                // Crear álbum
                post {
                    try {
                        val request = call.receive<CreateAlbumRequest>()
                        val album = albumesService.createAlbum(request)
                        call.respond(HttpStatusCode.Created, album)
                    } catch (e: IllegalArgumentException) {
                        call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Listar todos los álbumes
                get {
                    try {
                        val albumes = albumesService.getAllAlbumes()
                        call.respond(HttpStatusCode.OK, albumes)
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Obtener álbum por ID
                get("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@get call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        val album = albumesService.getAlbumById(id)
                        call.respond(HttpStatusCode.OK, album)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Actualizar álbum
                put("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@put call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        val request = call.receive<UpdateAlbumRequest>()
                        val album = albumesService.updateAlbum(id, request)
                        call.respond(HttpStatusCode.OK, album)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Eliminar álbum
                delete("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@delete call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        albumesService.deleteAlbum(id)
                        call.respond(HttpStatusCode.NoContent)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }
            }

            // RUTAS TRACKS
            route("/tracks") {
                // Crear track
                post {
                    try {
                        val request = call.receive<CreateTrackRequest>()
                        val track = tracksService.createTrack(request)
                        call.respond(HttpStatusCode.Created, track)
                    } catch (e: IllegalArgumentException) {
                        call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Listar todos los tracks
                get {
                    try {
                        val tracks = tracksService.getAllTracks()
                        call.respond(HttpStatusCode.OK, tracks)
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Obtener track por ID
                get("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@get call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        val track = tracksService.getTrackById(id)
                        call.respond(HttpStatusCode.OK, track)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Actualizar track
                put("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@put call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        val request = call.receive<UpdateTrackRequest>()
                        val track = tracksService.updateTrack(id, request)
                        call.respond(HttpStatusCode.OK, track)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }

                // Eliminar track
                delete("/{id}") {
                    try {
                        val id = call.parameters["id"] ?: return@delete call.respond(
                            HttpStatusCode.BadRequest,
                            mapOf("error" to "ID no proporcionado")
                        )
                        tracksService.deleteTrack(id)
                        call.respond(HttpStatusCode.NoContent)
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to e.message))
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.InternalServerError, mapOf("error" to e.message))
                    }
                }
            }
        }
    }
}
