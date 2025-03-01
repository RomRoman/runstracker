package com.roko.run.location

import android.location.Location
import com.roko.core.domain.location.LocationWithAltitude

fun Location.toLocationWithAltitude() = LocationWithAltitude(
    location = com.roko.core.domain.location.Location(
        latitude = latitude,
        longitude = longitude
    ),
    altitude = altitude
)