package com.roko.run.presentation.active_run.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.JointType
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.Polyline
import com.roko.core.domain.location.LocationTimestamp

@Composable
fun RunstrackerPolylines(
    locations: List<List<LocationTimestamp>>,
    modifier: Modifier = Modifier
) {
    val polylines = remember(locations) {
        locations.map {
            it.zipWithNext { stamp1, stamp2 ->
                PolylineUi(
                    location1 = stamp1.location.location,
                    location2 = stamp2.location.location,
                    color = PolylineColorCalculator.locationsToColor(
                        location1 = stamp1,
                        location2 = stamp2
                    )
                )
            }
        }
    }
    polylines.forEach { polyline ->
        polyline.forEach { polylineUi ->
            Polyline(
                points = listOf(
                    LatLng(polylineUi.location1.latitude, polylineUi.location1.longitude),
                    LatLng(polylineUi.location2.latitude, polylineUi.location2.longitude)
                ),
                color = polylineUi.color,
                jointType = JointType.BEVEL
            )
        }
    }
}