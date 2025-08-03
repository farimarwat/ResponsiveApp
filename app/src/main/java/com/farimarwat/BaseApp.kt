package com.farimarwat

import android.app.Application
import com.farimarwat.adaptivetutorial.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import timber.log.Timber

class BaseApp: Application() {
    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
        startKoin {
            androidContext(this@BaseApp)
            modules(appModule)
        }
    }
}