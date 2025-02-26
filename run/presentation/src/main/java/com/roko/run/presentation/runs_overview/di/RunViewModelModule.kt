package com.roko.run.presentation.runs_overview.di

import com.roko.run.presentation.runs_overview.RunsOverviewViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val runViewModelModule = module {
    viewModelOf(::RunsOverviewViewModel)
}