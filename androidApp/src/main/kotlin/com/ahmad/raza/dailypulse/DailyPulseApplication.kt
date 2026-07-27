package com.ahmad.raza.dailypulse

import android.app.Application
import com.ahmad.raza.dailypulse.di.databaseModule
import com.ahmad.raza.dailypulse.di.sharedKoinModules
import com.ahmad.raza.dailypulse.di.viewModelsModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class DailyPulseApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        val modules = sharedKoinModules + viewModelsModule + databaseModule

        startKoin {
            androidContext(this@DailyPulseApplication)
            modules(modules)
        }
    }
}