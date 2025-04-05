package com.roko.run.presentation.active_run.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roko.core.presentation.designsystem.RunsTrackerTheme
import com.roko.core.presentation.designsystem.RunstrackerGreen30
import com.roko.core.presentation.ui.formatted
import com.roko.core.presentation.ui.toFormattedHeartRate
import com.roko.core.presentation.ui.toFormattedKm
import com.roko.core.presentation.ui.toFormattedPace
import com.roko.run.domain.RunData
import com.roko.run.presentation.R
import kotlinx.coroutines.delay
import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes

@Composable
fun RunDataCard(
    elapsedTime: Duration,
    runData: RunData,
    modifier: Modifier = Modifier,
    isConnectedToInternet: Boolean = true,
    showConnectivityState: Boolean = false
) {

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(15.dp))

    ) {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.8f))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            RunDataItem(
                title = stringResource(R.string.duration),
                value = elapsedTime.formatted(),
                valueFontSize = 32.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                RunDataItem(
                    title = stringResource(R.string.distance),
                    value = (runData.distanceMeters / 1_000.0).toFormattedKm(),
                    modifier = Modifier
                        .defaultMinSize(minWidth = 75.dp)
                )
                RunDataItem(
                    title = stringResource(R.string.heart_rate),
                    value = runData.heartRates.lastOrNull().toFormattedHeartRate(),
                    modifier = Modifier
                        .defaultMinSize(minWidth = 75.dp)
                )
                RunDataItem(
                    title = stringResource(R.string.pace),
                    value = elapsedTime.toFormattedPace(
                        distanceKm = (runData.distanceMeters / 1_000.0)
                    ),
                    modifier = Modifier
                        .defaultMinSize(minWidth = 75.dp)
                )
            }
        }

        ConnectivityState(
            isConnectedToInternet = isConnectedToInternet,
            modifier = Modifier
                .align(Alignment.BottomCenter),
            showConnectivityState = showConnectivityState

        )
    }

}

@Composable
private fun ConnectivityState(
    isConnectedToInternet: Boolean,
    modifier: Modifier = Modifier,
    showConnectivityState: Boolean = false
) {

    var show by remember { mutableStateOf(showConnectivityState) }

    LaunchedEffect(key1 = isConnectedToInternet) {
        if (isConnectedToInternet) {
            delay(3_000)
            show = false
        } else {
            show = true
        }
    }

    AnimatedVisibility(
        visible = show,
        enter = slideInVertically(animationSpec = tween(200), initialOffsetY = { it }),
        exit = slideOutVertically(animationSpec = tween(200), targetOffsetY = { it }),
        modifier = modifier
    ) {

        Text(
            text = if (isConnectedToInternet)
                stringResource(R.string.connected_to_internet)
            else stringResource(R.string.not_connected_to_internet),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 10.sp,
            textAlign = TextAlign.Center,
            lineHeight = 10.sp,
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .background(
                    color = if (isConnectedToInternet)
                        RunstrackerGreen30
                    else MaterialTheme.colorScheme.error.copy(alpha = 0.6f)
                )
        )
    }

}

@Composable
private fun RunDataItem(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
    valueFontSize: TextUnit = 16.sp
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 12.sp
        )
        Text(
            text = value,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = valueFontSize
        )
    }
}

@Preview
@Composable
private fun RunDataCardPreview() {
    RunsTrackerTheme {
        RunDataCard(
            elapsedTime = 10.minutes,
            runData = RunData(
                distanceMeters = 3425,
                pace = 3.minutes
            ),
            showConnectivityState = true
        )
    }
}