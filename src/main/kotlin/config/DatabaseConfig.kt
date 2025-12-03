package com.musicapi.config

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import io.ktor.server.application.*
import org.jetbrains.exposed.sql.Database

object DatabaseConfig {
    private var dataSource: HikariDataSource? = null

    fun init(environment: ApplicationEnvironment) {
        dataSource = hikari(environment)
        Database.connect(dataSource!!)
    }

    private fun hikari(environment: ApplicationEnvironment): HikariDataSource {
        val config = HikariConfig().apply {
            driverClassName = environment.config.property("database.driver").getString()
            jdbcUrl = environment.config.property("database.jdbcUrl").getString()
            username = environment.config.property("database.user").getString()
            password = environment.config.property("database.password").getString()
            maximumPoolSize = 10
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }
        return HikariDataSource(config)
    }
}