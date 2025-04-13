package com.roko.core.database.mappers

import com.roko.core.database.entities.RunEntity
import com.roko.core.domain.location.Location
import com.roko.core.domain.run.Run
import org.bson.types.ObjectId
import java.time.Instant
import java.time.ZoneId
import kotlin.time.Duration.Companion.milliseconds

fun RunEntity.toRun() = Run(
    id = id,
    duration = durationMillis.milliseconds,
    dateTimeUtc = Instant.parse(dataTimeUtc).atZone(ZoneId.of("UTC")),
    distanceMeters = distanceMeters,
    location = Location(
        latitude = latitude,
        longitude = longitude
    ),
    maxSpeedKmh = maxSpeedKmh,
    totalElevationMeters = totalElevationMeters,
    mapPictureUrl = mapPictureUrl,
    avgHeartRate = avgHeartRate,
    maxHeartRate = maxHeartRate,
    isSynchronized = isSynchronized
)

fun Run.toRunEntity() = RunEntity(
    id = id ?: ObjectId().toHexString(),
    durationMillis = duration.inWholeMilliseconds,
    distanceMeters = distanceMeters,
    maxSpeedKmh = maxSpeedKmh,
    dataTimeUtc = dateTimeUtc.toInstant().toString(),
    latitude = location.latitude,
    longitude = location.longitude,
    avgSpeedKmh = avgSpeedKmh,
    totalElevationMeters = totalElevationMeters,
    mapPictureUrl = mapPictureUrl,
    avgHeartRate = avgHeartRate,
    maxHeartRate = maxHeartRate,
    isSynchronized = isSynchronized
)