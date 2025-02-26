package com.roko.core.data.di

import com.roko.core.data.auth.EncryptedSessionStorage
import com.roko.core.data.networking.HttpClientFactory
import com.roko.core.domain.SessionStorage
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val coreDataModule = module {
    single {
        HttpClientFactory(it.get()).build()
    }

    singleOf(::EncryptedSessionStorage).bind<SessionStorage>()
}