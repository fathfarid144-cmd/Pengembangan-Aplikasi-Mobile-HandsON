package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File
import java.util.Properties

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // Tantangan Modul 7: driver desktop memakai berkas agar data bertahan lintas restart
        val dbFile = File(System.getProperty("java.io.tmpdir"), "laporkampus_p7.db")
        return JdbcSqliteDriver(
            url = "jdbc:sqlite:${dbFile.absolutePath}",
            properties = Properties(),
            schema = AppDatabase.Schema
        )
    }
}
