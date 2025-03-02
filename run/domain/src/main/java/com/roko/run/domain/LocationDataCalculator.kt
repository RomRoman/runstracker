package com.roko.run.domain

import com.roko.core.domain.location.LocationTimestamp
import kotlin.math.roundToInt
import kotlin.time.DurationUnit

object LocationDataCalculator {

    fun getTotalDistanceMeters(locations: List<List<LocationTimestamp>>): Int {
        return locations
            .sumOf { timestampsPerLine ->
                timestampsPerLine.zipWithNext { location1, location2 ->
                    location1.location.location.distanceTo(location2.location.location)
                }.sum().roundToInt()
            }
    }

    fun getMaxSpeedKhm(locations: List<List<LocationTimestamp>>): Double {
        return locations.maxOf { locationSet ->
            locationSet.zipWithNext { location1, location2 ->
                val distance = location1.location.location.distanceTo(
                    other = location2.location.location
                )
                val hoursDiff = (location2.durationTimeStamp - location1.durationTimeStamp)
                    .toDouble(DurationUnit.HOURS)

                if (hoursDiff == 0.0) {
                    0.0
                } else {
                    (distance / 1_000.0) / hoursDiff
                }
            }.maxOrNull() ?: 0.0
        }
    }

    fun getTotalElevationMeters(locations: List<List<LocationTimestamp>>): Int {
        return locations.sumOf { locationSet ->
            locationSet.zipWithNext { location1, location2 ->
                val alt1 = location1.location.altitude
                val alt2 = location2.location.altitude
                (alt2 - alt1).coerceAtLeast(0.0)
            }.sum().roundToInt()
        }
    }
}