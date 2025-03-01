package com.roko.run.presentation.active_run.map

import androidx.compose.ui.graphics.Color
import com.roko.core.domain.location.Location

data class PolylineUi(
    val location1: Location,
    val location2: Location,
    val color: Color,
)
