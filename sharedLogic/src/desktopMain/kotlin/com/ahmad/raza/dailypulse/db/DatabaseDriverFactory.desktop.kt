package com.ahmad.raza.dailypulse.db

import ahmad.raza.dailypulse.db.DailyPulseDatabase
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver? {
        return JdbcSqliteDriver(
            url = "jdbc:sqlite:DailyPulseDatabase.db",
            schema = DailyPulseDatabase.Schema
        )
    }
}