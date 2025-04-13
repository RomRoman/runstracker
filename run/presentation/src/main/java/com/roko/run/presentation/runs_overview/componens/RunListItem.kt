@file:OptIn(ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)

package com.roko.run.presentation.runs_overview.componens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.roko.core.domain.location.Location
import com.roko.core.domain.run.Run
import com.roko.core.presentation.designsystem.CalendarIcon
import com.roko.core.presentation.designsystem.CrossIcon
import com.roko.core.presentation.designsystem.KeyboardArrowDownIcon
import com.roko.core.presentation.designsystem.KeyboardArrowUpIcon
import com.roko.core.presentation.designsystem.LocationIcon
import com.roko.core.presentation.designsystem.RunOutlinedIcon
import com.roko.core.presentation.designsystem.RunsTrackerTheme
import com.roko.run.presentation.R
import com.roko.run.presentation.runs_overview.mappers.toRunUi
import com.roko.run.presentation.runs_overview.model.RunDataUi
import com.roko.run.presentation.runs_overview.model.RunUi
import java.time.ZonedDateTime
import kotlin.math.max
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

@Composable
fun RunListItem(
    runUi: RunUi,
    onDeleteClick: () -> Unit,
    getAddress: suspend (Location) -> String?,
    modifier: Modifier = Modifier
) {
    var showDropDown by remember {
        mutableStateOf(false)
    }
    var expanded by rememberSaveable {
        mutableStateOf(false)
    }

    var addressString: String? by rememberSaveable { mutableStateOf(null ) }
    val unknownAddressString = stringResource(R.string.unknown_address)

    Box {
        Column(
            modifier = modifier
                .clip(RoundedCornerShape(15.dp))
                .background(MaterialTheme.colorScheme.surface)
                .combinedClickable(
                    onClick = {},
                    onLongClick = {
                        showDropDown = true
                    }
                )
                .padding(horizontal =  16.dp)
                .padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RunningDateSection(
                    dateTime = runUi.dateTime
                )
                Box {
                    IconButton(
                        onClick = {
                            showDropDown = true
                        }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = stringResource(com.roko.core.presentation.designsystem.R.string.more_options),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    DropdownMenu(
                        expanded = showDropDown,
                        onDismissRequest = {
                            showDropDown = false
                        }
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = stringResource(R.string.delete)
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = CrossIcon,
                                    contentDescription = stringResource(R.string.delete)
                                )
                            },
                            onClick = {
                                showDropDown = false
                                onDeleteClick()
                            }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            MapImage(imageUrl = runUi.mapPictureUrl)
            Spacer(modifier = Modifier.height(16.dp))
            RunningTimeSection(
                duration = runUi.duration,
                isRunSynchronized = runUi.isSynchronized,
                modifier = Modifier.fillMaxWidth()
            )
            IconButton(
                onClick = { expanded = !expanded },
            ) {
                Icon(
                    imageVector = if (expanded) {
                        KeyboardArrowUpIcon
                    } else KeyboardArrowDownIcon,
                    contentDescription = if (expanded) {
                        stringResource(R.string.shrink)
                    } else stringResource(R.string.expand),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .size(20.dp)
                )
            }
            if (expanded) {
                LaunchedEffect(runUi.location) {
                    if(addressString == null) {
                        addressString = getAddress(runUi.location) ?: unknownAddressString
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .clickable { expanded = !expanded },
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                    )
                    RunningLocationSection(
                        locationString = addressString ?: "..."
                    )
                    DataGrid(
                        run = runUi,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun MapImage(
    imageUrl: String?,
    modifier: Modifier = Modifier
) {
    val mapImageShape = RoundedCornerShape(15.dp)
    SubcomposeAsyncImage(
        model = imageUrl,
        contentDescription = stringResource(R.string.run_map),
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16 / 9f)
            .clip(mapImageShape)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                shape = mapImageShape
            ),
        loading = {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(40.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        },
        error = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.errorContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.error_coudnt_load_image),
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    )
}

@Composable
private fun RunningTimeSection(
    duration: String,
    modifier: Modifier = Modifier,
    isRunSynchronized: Boolean = true,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(10.dp)
                )
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = RunOutlinedIcon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.total_running_time),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = duration,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        if (!isRunSynchronized) {
            Icon(
                imageVector = Icons.Outlined.Warning,
                contentDescription = stringResource(R.string.dont_synchronized),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

}

@Composable
private fun RunningDateSection(
    dateTime: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = CalendarIcon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = dateTime,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun RunningLocationSection(
    locationString: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = LocationIcon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = locationString,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

}

@Composable
fun DataGrid(
    run: RunUi,
    modifier: Modifier = Modifier
) {
    val runDataUiList = listOf(
        RunDataUi(
            name = stringResource(R.string.distance),
            value = run.distance
        ),
        RunDataUi(
            name = stringResource(R.string.pace),
            value = run.pace
        ),
        RunDataUi(
            name = stringResource(R.string.avg_speed),
            value = run.avgSpeed
        ),
        RunDataUi(
            name = stringResource(R.string.max_speed),
            value = run.maxSpeed
        ),
        RunDataUi(
            name = stringResource(R.string.total_elevation),
            value = run.totalElevation
        ),
        RunDataUi(
            name = stringResource(R.string.avg_heart_rate),
            value = run.avgHeartRate
        ),
        RunDataUi(
            name = stringResource(R.string.max_heart_rate),
            value = run.maxHeartRate
        ),
    )
    var maxWidthPx by remember {
        mutableIntStateOf(0)
    }
    val maxWidthDp = with(LocalDensity.current) { maxWidthPx.toDp() }

    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        runDataUiList.forEach { run ->
            DataGridCell(
                runData = run,
                modifier = Modifier
                    .defaultMinSize(minWidth = maxWidthDp)
                    .onSizeChanged {
                        maxWidthPx = max(maxWidthPx, it.width)
                    }
            )
        }
    }

}

@Composable
private fun DataGridCell(
    runData: RunDataUi,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = runData.name,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 12.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = runData.value,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }

}

@Preview
@Composable
private fun RunListItemPreview() {
    RunsTrackerTheme {
        RunListItem(
            runUi = Run(
                id = "111",
                duration = 10.minutes + 33.seconds,
                dateTimeUtc = ZonedDateTime.now(),
                distanceMeters = 2365,
                location = Location(0.0, 0.0),
                maxSpeedKmh = 15.764,
                totalElevationMeters = 45,
                mapPictureUrl = null,
                avgHeartRate = 105,
                maxHeartRate = 147,
                isSynchronized = false
            ).toRunUi(),
            onDeleteClick = {},
            getAddress = { "Unknown Location" }
        )
    }
}