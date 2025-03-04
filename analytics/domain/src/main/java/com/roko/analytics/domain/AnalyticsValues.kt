package com.roko.analytics.domain

import kotlin.time.Duration

data class AnalyticsValues(
    val totalDistanceRunMeters: Int = 0,
    val totalTimeRunMillis: Duration = Duration.ZERO,
    val fastestEverRunKmh: Double = 0.0,
    val avgDistancePerRunMeters: Double = 0.0,
    val avgPacePerRunSec: Double = 0.0
 )
