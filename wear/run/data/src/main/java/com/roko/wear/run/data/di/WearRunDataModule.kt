package com.roko.wear.run.data.di

import com.roko.wear.run.data.HealthServicesExerciseTracker
import com.roko.wear.run.domain.ExerciseTracker
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val werRunDataModule = module {
    singleOf(::HealthServicesExerciseTracker).bind<ExerciseTracker>()
}