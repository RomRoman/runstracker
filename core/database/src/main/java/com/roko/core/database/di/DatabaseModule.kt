package com.roko.core.database.di

import androidx.room.Room
import com.roko.core.database.RoomLocalRunDataSource
import com.roko.core.database.RunDatabase
import com.roko.core.domain.run.LocalRunDatasource
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidApplication(),
            RunDatabase::class.java,
            "runs.db"
        ).build()
    }

    single { get<RunDatabase>().runDao }
    single { get<RunDatabase>().runPendingSyncDao }

    singleOf(::RoomLocalRunDataSource).bind<LocalRunDatasource>()
}