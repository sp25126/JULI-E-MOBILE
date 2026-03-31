package com.juliassistant.juliE

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class JuliEApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize Timber logging (debug builds only)
        if (BuildConfig.ENABLE_LOGGING) {
            Timber.plant(Timber.DebugTree())
        }
    }
}
