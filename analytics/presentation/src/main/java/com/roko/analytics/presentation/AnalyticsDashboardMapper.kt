package com.roko.analytics.presentation

import com.roko.analytics.domain.AnalyticsValues
import com.roko.core.presentation.ui.formatted
import com.roko.core.presentation.ui.toFormattedKm
import com.roko.core.presentation.ui.toFormattedKmh
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds
import kotlin.time.DurationUnit

fun Duration.toFormattedTotalTime(): String {
    val days = toLong(DurationUnit.DAYS)
    val hours = toLong(DurationUnit.HOURS) % 24
    val minutes = toLong(DurationUnit.MINUTES) %60

    return "${days}d ${hours}h ${minutes}m"
}

fun AnalyticsValues.toAnalyticsDashboardState(): AnalyticsDashboardState {
    return AnalyticsDashboardState(
        totalDistanceRun = (totalDistanceRunMeters / 1_000.0).toFormattedKm(),
        totalTimeRun = totalTimeRunMillis.toFormattedTotalTime(),
        fastestEverRun = fastestEverRunKmh.toFormattedKmh(),
        avgDistance = (avgDistancePerRunMeters / 1_000.0).toFormattedKm(),
        avgPace = avgPacePerRunSec.seconds.formatted()

    )
}