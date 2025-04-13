package com.roko.run.presentation.active_run

import com.roko.core.domain.location.Location
import com.roko.run.domain.RunData
import kotlin.time.Duration

data class ActiveRunState(
    val elapsedTime: Duration = Duration.ZERO,
    val runData: RunData = RunData(),
    val shouldTrack: Boolean = false,
    val hasStartedRunning: Boolean = false,
    val currentLocation: Location? = null,
    val isRunFinished: Boolean = false,
    val isSavingRun: Boolean = false,
    val showLocationRational: Boolean = false,
    val showNotificationRational: Boolean = false,
    val isConnectedToInternet: Boolean = false,
)
