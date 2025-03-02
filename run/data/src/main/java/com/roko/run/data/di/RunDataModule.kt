package com.roko.run.data.di

import com.roko.run.data.CreateRunWorker
import com.roko.run.data.DeleteRunWorker
import com.roko.run.data.FetchRunWorker
import org.koin.androidx.workmanager.dsl.workerOf
import org.koin.dsl.module

val runDataModule = module {
    workerOf(::CreateRunWorker)
    workerOf(::FetchRunWorker)
    workerOf(::DeleteRunWorker)

}