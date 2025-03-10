package com.roko.wear.app.presentation

import android.app.Application
import com.roko.core.connectivity.data.di.coreConnectivityDataModule
import com.roko.wear.app.presentation.di.appModule
import com.roko.wear.run.data.di.werRunDataModule
import com.roko.wear.run.presentation.di.wearRunPresentationModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RunstrackerWearApp: Application() {

    val applicationScope = CoroutineScope(SupervisorJob())

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@RunstrackerWearApp)
            modules(
                appModule,
                wearRunPresentationModule,
                werRunDataModule,
                coreConnectivityDataModule
            )
        }
    }
}