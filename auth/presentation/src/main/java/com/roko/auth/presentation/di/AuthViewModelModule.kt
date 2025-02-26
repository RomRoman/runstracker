package com.roko.auth.presentation.di

import com.roko.auth.presentation.login.LoginViewModel
import com.roko.auth.presentation.register.RegisterViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val authViewModelModule = module {
    // Injection of ViewModel
    viewModelOf(::RegisterViewModel)
    viewModelOf(::LoginViewModel)
}