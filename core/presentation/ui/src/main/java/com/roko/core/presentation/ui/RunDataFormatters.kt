package com.roko.core.presentation.ui

import java.util.Locale
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.roundToInt
import kotlin.time.Duration

fun Duration.formatted(): String {
    val totalSeconds = inWholeSeconds
    val hours = String.format(Locale.getDefault(), "%02d", totalSeconds / 3600)
    val minutes = String.format(Locale.getDefault(),"%02d", (totalSeconds % 3600) / 60)
    val seconds = String.format(Locale.getDefault(), "%02d", totalSeconds % 60)

    return "$hours:$minutes:$seconds"
}

fun Double.toFormattedKm() = "${roundToDecimals(1)} km"

fun Double.toFormattedKmh() = "${roundToDecimals(1)} km/h"

fun Int.toFormattedMeters() = "$this m"

fun Duration.toFormattedPace(distanceKm: Double): String {
    if (this == Duration.ZERO || distanceKm <= 0.0) {
        return "-"
    }
    val secondPerKm = (this.inWholeSeconds / distanceKm).roundToInt()
    val avgPaceMinutes = secondPerKm / 60
    val avgPaceSeconds = String.format(Locale.getDefault(), "%02d", secondPerKm % 60)

    return "$avgPaceMinutes:$avgPaceSeconds / km"
}

fun Int?.toFormattedHeartRate() = if (this != null) "$this bpm" else "-"


private fun Double.roundToDecimals(decimalCount: Int): Double {
    val factor = 10f.pow(decimalCount)
    return round(this * factor) / factor
}