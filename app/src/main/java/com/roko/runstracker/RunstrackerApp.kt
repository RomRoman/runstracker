package com.roko.runstracker

import android.app.Application
import android.content.Context
import com.google.android.play.core.splitcompat.SplitCompat
import com.roko.auth.data.di.authDataModule
import com.roko.auth.presentation.di.authViewModelModule
import com.roko.core.connectivity.data.di.coreConnectivityDataModule
import com.roko.core.data.di.coreDataModule
import com.roko.core.database.di.databaseModule
import com.roko.run.data.di.runDataModule
import com.roko.run.location.di.locationModule
import com.roko.run.network.di.networkModule
import com.roko.run.presentation.di.runViewModelModule
import com.roko.runstracker.di.appModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.androidx.workmanager.koin.workManagerFactory
import org.koin.core.context.startKoin
import timber.log.Timber

class RunstrackerApp: Application() {

    val applicationScope = CoroutineScope(SupervisorJob())

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        startKoin {
            androidLogger()
            androidContext(this@RunstrackerApp)
            workManagerFactory() // to inject workers
            modules(
                appModule,
                authDataModule,
                authViewModelModule,
                coreDataModule,
                runViewModelModule,
                locationModule,
                databaseModule,
                networkModule,
                runDataModule,
                coreConnectivityDataModule
            )
        }
    }

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
        SplitCompat.install(this)
    }

}