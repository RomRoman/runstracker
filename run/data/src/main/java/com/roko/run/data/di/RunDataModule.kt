package com.roko.run.data.di

import com.roko.core.domain.SyncRunScheduler
import com.roko.run.data.CreateRunWorker
import com.roko.run.data.DeleteRunWorker
import com.roko.run.data.FetchRunsWorker
import com.roko.run.data.SyncRunWorkerScheduler
import com.roko.run.data.connectivity.PhoneToWatchConnector
import com.roko.run.domain.WatchConnector
import org.koin.androidx.workmanager.dsl.workerOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val runDataModule = module {
    workerOf(::CreateRunWorker)
    workerOf(::FetchRunsWorker)
    workerOf(::DeleteRunWorker)

    singleOf(::SyncRunWorkerScheduler).bind<SyncRunScheduler>()
    singleOf(::PhoneToWatchConnector).bind<WatchConnector>()

}