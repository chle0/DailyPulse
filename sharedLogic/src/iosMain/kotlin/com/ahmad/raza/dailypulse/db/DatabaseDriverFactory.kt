package com.ahmad.raza.dailypulse.db

import ahmad.raza.dailypulse.db.DailyPulseDatabase
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver

actual class DatabaseDriverFactory() {

    actual fun createDriver(): SqlDriver? = NativeSqliteDriver(
        schema = DailyPulseDatabase.Schema,
        name = "DailyPulse.Database.db"
    )
}