package com.roko.runstracker

import android.app.Application
import com.roko.auth.data.di.authDataModule
import com.roko.auth.presentation.di.authViewModelModule
import com.roko.core.data.di.coreDataModule
import com.roko.run.presentation.runs_overview.di.runViewModelModule
import com.roko.runstracker.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import timber.log.Timber

class RunstrackerApp: Application() {


    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        startKoin {
            androidLogger()
            androidContext(this@RunstrackerApp)
            modules(
                appModule,
                authDataModule,
                authViewModelModule,
                coreDataModule,
                runViewModelModule
            )
        }
    }
}