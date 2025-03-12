package com.roko.run.presentation.di

import android.location.Geocoder
import com.roko.run.domain.RunningTracker
import com.roko.run.presentation.active_run.ActiveRunViewModel
import com.roko.run.presentation.runs_overview.RunsOverviewViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import java.util.Locale

val runViewModelModule = module {
    viewModelOf(::RunsOverviewViewModel)
    viewModelOf(::ActiveRunViewModel)

    singleOf(::RunningTracker)
    single {
        get<RunningTracker>().elapsedTime
    }

    single<Geocoder> {
        Geocoder(androidContext(), Locale.getDefault())
    }

}