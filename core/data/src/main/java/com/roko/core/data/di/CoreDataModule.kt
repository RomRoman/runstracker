package com.roko.core.data.di

import com.roko.core.data.auth.EncryptedSessionStorage
import com.roko.core.data.networking.AndroidInternetConnectivityObserver
import com.roko.core.data.networking.HttpClientFactory
import com.roko.core.data.run.OfflineFirstRunRepository
import com.roko.core.domain.InternetConnectivityObserver
import com.roko.core.domain.SessionStorage
import com.roko.core.domain.run.RunRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val coreDataModule = module {
    single {
        HttpClientFactory(get()).build()
    }

    singleOf(::AndroidInternetConnectivityObserver).bind<InternetConnectivityObserver>()

    singleOf(::EncryptedSessionStorage).bind<SessionStorage>()

    singleOf(::OfflineFirstRunRepository).bind<RunRepository>()
}