package com.roko.run.presentation.runs_overview.mappers

import com.roko.core.domain.run.Run
import com.roko.core.presentation.ui.formatted
import com.roko.core.presentation.ui.toFormattedHeartRate
import com.roko.core.presentation.ui.toFormattedKm
import com.roko.core.presentation.ui.toFormattedKmh
import com.roko.core.presentation.ui.toFormattedMeters
import com.roko.core.presentation.ui.toFormattedPace
import com.roko.run.presentation.runs_overview.model.RunUi
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun Run.toRunUi(): RunUi {
    val dateTimeInLocalTime = dateTimeUtc
        .withZoneSameInstant(ZoneId.systemDefault())
    val formattedDateTime = DateTimeFormatter
        .ofPattern("MMM dd, yyyy - hh:mma")
        .format(dateTimeInLocalTime)

    val distanceKm = distanceMeters / 1_000.0

    return RunUi(
        id = id!!,
        duration = duration.formatted(),
        dateTime = formattedDateTime,
        distance = distanceKm.toFormattedKm(),
        location = location,
        avgSpeed = avgSpeedKmh.toFormattedKmh(),
        maxSpeed = maxSpeedKmh.toFormattedKmh(),
        pace = duration.toFormattedPace(distanceKm),
        totalElevation = totalElevationMeters.toFormattedMeters(),
        mapPictureUrl = mapPictureUrl,
        avgHeartRate = avgHeartRate.toFormattedHeartRate(),
        maxHeartRate = maxHeartRate.toFormattedHeartRate(),
        isSynchronized = isSynchronized
    )
}