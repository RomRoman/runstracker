package com.roko.run.network

import com.roko.core.domain.location.Location
import com.roko.core.domain.run.Run
import java.time.Instant
import java.time.ZoneId
import kotlin.time.Duration.Companion.milliseconds

fun RunDto.toRun() = Run(
    id = id,
    duration = durationMillis.milliseconds,
    dateTimeUtc = Instant.parse(dateTimeUtc).atZone(ZoneId.of("UTC")),
    distanceMeters = distanceMeters,
    location = Location(lat, long),
    maxSpeedKmh = maxSpeedKmh,
    totalElevationMeters = totalElevationMeters,
    mapPictureUrl = mapPictureUrl,
    avgHeartRate = avgHeartRate,
    maxHeartRate = maxHeartRate,
    isSynchronized = true
)

fun Run.toCreateRunRequest() = CreateRunRequest(
    id = id!!,
    durationMillis = duration.inWholeMilliseconds,
    distanceMeters = distanceMeters,
    lat = location.latitude,
    long = location.longitude,
    avgSpeedKmh = avgSpeedKmh,
    maxSpeedKmh = maxSpeedKmh,
    totalElevationMeters = totalElevationMeters,
    epochMillis = dateTimeUtc.toEpochSecond() * 1_000,
    avgHeartRate = avgHeartRate,
    maxHeartRate = maxHeartRate
)