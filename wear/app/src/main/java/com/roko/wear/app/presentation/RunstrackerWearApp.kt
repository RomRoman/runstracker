package com.roko.wear.app.presentation

import android.app.Application
import com.roko.wear.run.data.di.werRunDataModule
import com.roko.wear.run.presentation.di.wearRunPresentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RunstrackerWearApp: Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@RunstrackerWearApp)
            modules(
                wearRunPresentationModule,
                werRunDataModule
            )
        }
    }
}