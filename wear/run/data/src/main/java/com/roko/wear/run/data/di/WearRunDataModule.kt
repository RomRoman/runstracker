package com.roko.wear.run.data.di

import com.roko.wear.run.data.HealthServicesExerciseTracker
import com.roko.wear.run.data.WatchToPhoneConnector
import com.roko.wear.run.domain.ExerciseTracker
import com.roko.wear.run.domain.PhoneConnector
import com.roko.wear.run.domain.RunningWearTracker
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val werRunDataModule = module {
    singleOf(::HealthServicesExerciseTracker).bind<ExerciseTracker>()
    singleOf(::WatchToPhoneConnector).bind<PhoneConnector>()
    singleOf(::RunningWearTracker)
    single {
        get<RunningWearTracker>().elapsedTime
    }
}