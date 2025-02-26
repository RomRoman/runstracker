package com.roko.auth.data.di

import com.roko.auth.data.AuthRepositoryImpl
import com.roko.auth.data.EmailPatternValidator
import com.roko.auth.domain.AuthRepository
import com.roko.auth.domain.PatternValidator
import com.roko.auth.domain.UserDataValidator
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module


val authDataModule = module {

    // Declared dependencies
    single<PatternValidator> {
        EmailPatternValidator
    }

    // Injection
    singleOf(::UserDataValidator)
    singleOf(::AuthRepositoryImpl).bind<AuthRepository>()
}