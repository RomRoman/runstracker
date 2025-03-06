package com.roko.wear.app.presentation.di

import com.roko.wear.app.presentation.RunstrackerWearApp
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module

val appModule = module {
    single {
        (androidApplication() as RunstrackerWearApp).applicationScope
    }
}