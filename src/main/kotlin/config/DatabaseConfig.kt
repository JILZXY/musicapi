package com.config

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database

object DatabaseConfig {
    fun init() {
        Database.connect(hikari())
    }

    private fun hikari(): HikariDataSource {
        val config = HikariConfig().apply {
            // REEMPLAZA ESTOS VALORES CON TUS CREDENCIALES
            jdbcUrl = "jdbc:postgresql://localhost:5432/music_db"
            driverClassName = "org.postgresql.Driver"
            username = "tu_usuario"
            password = "tu_password"
            maximumPoolSize = 10
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }
        return HikariDataSource(config)
    }
}