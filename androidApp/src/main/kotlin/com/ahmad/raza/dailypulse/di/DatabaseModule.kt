package com.ahmad.raza.dailypulse.di

import ahmad.raza.dailypulse.db.DailyPulseDatabase
import app.cash.sqldelight.db.SqlDriver
import com.ahmad.raza.dailypulse.db.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {
    single<SqlDriver> { DatabaseDriverFactory(androidContext()).createDriver()!! }
    single<DailyPulseDatabase> { DailyPulseDatabase(get()) }
}