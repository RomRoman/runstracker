package com.roko.run.presentation.runs_overview.model

import com.roko.core.domain.location.Location

data class RunUi(
    val id: String,
    val duration: String,
    val dateTime: String,
    val distance: String,
    val location: Location,
    val avgSpeed: String,
    val maxSpeed: String,
    val pace: String,
    val totalElevation: String,
    val avgHeartRate: String,
    val maxHeartRate: String,
    val mapPictureUrl: String?,
    val isSynchronized: Boolean
)
