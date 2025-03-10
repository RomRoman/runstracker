package com.roko.wear.run.presentation.di

import com.roko.wear.run.presentation.TrackerViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val wearRunPresentationModule = module {



    viewModelOf(::TrackerViewModel)
}