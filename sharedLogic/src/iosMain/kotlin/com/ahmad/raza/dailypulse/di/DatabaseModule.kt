package com.ahmad.raza.dailypulse.di

import ahmad.raza.dailypulse.db.DailyPulseDatabase
import app.cash.sqldelight.db.SqlDriver
import com.ahmad.raza.dailypulse.db.DatabaseDriverFactory
import org.koin.dsl.module

val databaseModule = module {
    single<SqlDriver> { DatabaseDriverFactory().createDriver()!! }
    single<DailyPulseDatabase> { DailyPulseDatabase(get()) }
}