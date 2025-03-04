package com.roko.analytics.data.di

import com.roko.analytics.data.RoomAnalyticsRepository
import com.roko.analytics.domain.AnalyticsRepository
import com.roko.core.database.RunDatabase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val analyticsDataModule = module {
    singleOf(::RoomAnalyticsRepository).bind<AnalyticsRepository>()
    single {
        get<RunDatabase>().analyticsDao
    }
}