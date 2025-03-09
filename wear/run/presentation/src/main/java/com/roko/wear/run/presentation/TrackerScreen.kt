package com.roko.wear.run.presentation

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.wear.compose.material3.FilledTonalIconButton
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.IconButtonDefaults
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.OutlinedIconButton
import androidx.wear.compose.material3.Text
import androidx.wear.compose.ui.tooling.preview.WearPreviewDevices
import androidx.wear.tooling.preview.devices.WearDevices
import com.roko.core.notification.ActiveRunService
import com.roko.core.presentation.designsystem.ExclamationMarkIcon
import com.roko.core.presentation.designsystem.FinishIcon
import com.roko.core.presentation.designsystem.PauseIcon
import com.roko.core.presentation.designsystem.StartIcon
import com.roko.core.presentation.designsystem_wear.RunstrackerWearTheme
import com.roko.core.presentation.ui.ObserveAsEvents
import com.roko.core.presentation.ui.formatted
import com.roko.core.presentation.ui.toFormattedHeartRate
import com.roko.core.presentation.ui.toFormattedKm
import com.roko.wear.run.presentation.ambient.AmbientObserver
import com.roko.wear.run.presentation.ambient.ambientMode
import com.roko.wear.run.presentation.components.RunDataCard
import org.koin.androidx.compose.koinViewModel

@Composable
fun TrackerScreenRoot(
    viewModel: TrackerViewModel = koinViewModel(),
    onServiceToggle: (isServiceRunning: Boolean) -> Unit,
) {
    val context = LocalContext.current
    val state = viewModel.state
    val isServiceActive by ActiveRunService.isServiceActive.collectAsStateWithLifecycle()
    LaunchedEffect(state.isRunActive, state.hasStartedRunning, isServiceActive) {
        if (state.isRunActive && !isServiceActive) {
            onServiceToggle(true)
        }
    }
    ObserveAsEvents(viewModel.events) { event ->
        when(event) {
            is TrackerEvent.Error -> {
                Toast.makeText(
                    context,
                    event.message.asString(context),
                    Toast.LENGTH_LONG
                ).show()
            }
            TrackerEvent.RunFinished -> {
                onServiceToggle(false)
            }
        }
    }
    TrackerScreenRootScreen(
        state = viewModel.state,
        onAction = viewModel::onAction
    )
}

@Composable
private fun TrackerScreenRootScreen(
    state: TrackerState,
    onAction: (TrackerAction) -> Unit
) {

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { perms ->
        val hasBodySensorsPermission = perms[Manifest.permission.BODY_SENSORS] == true
        onAction(TrackerAction.OnBodySensorPermissionResult(hasBodySensorsPermission))
    }

    val context = LocalContext.current
    LaunchedEffect(true) {
        val hasBodySensorsPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.BODY_SENSORS
        ) == PackageManager.PERMISSION_GRANTED
        onAction(TrackerAction.OnBodySensorPermissionResult(hasBodySensorsPermission))

        val hasNotificationPermission = if (Build.VERSION.SDK_INT >= 33) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }

        val permissions = mutableListOf<String>()

        if (!hasBodySensorsPermission) {
            permissions.add(Manifest.permission.BODY_SENSORS)
        }

        if (!hasNotificationPermission && Build.VERSION.SDK_INT >= 33) {
            permissions.add(Manifest.permission.POST_NOTIFICATIONS)
        }

        permissionLauncher.launch(permissions.toTypedArray())

    }

    AmbientObserver(
        onEnterAmbient = {
            onAction(TrackerAction.OnEnterAmbientMode(it.burnInProtectionRequired))
        },
        onExitAmbient = {
            onAction(TrackerAction.OnExitAmbientMode)
        }
    )

    if (state.isConnectedPhoneNearby) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .ambientMode(state.isAmbientMode, state.burnInProtectionRequired),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                HeartRateDataCard(
                    canTrackRate = state.canTrackHeartRate,
                    formattedHeartRate = state.heartRate.toFormattedHeartRate(),
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                RunDataCard(
                    title = stringResource(R.string.distance),
                    value = (state.distanceMeters / 1_000.0).toFormattedKm(),
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = state.elapsedDuration.formatted(),
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
            )
            Spacer(Modifier.height(8.dp))
            ButtonsPanel(
                isRunActive = state.isRunActive,
                isRunTrackable = state.isTrackable,
                hasStartedRunning = state.hasStartedRunning,
                onAction = onAction,
                modifier = Modifier
                    .fillMaxWidth()
            )
        }
    } else {
        DisconnectedState()
    }
}

@Composable
private fun ButtonsPanel(
    isRunActive: Boolean,
    isRunTrackable: Boolean,
    hasStartedRunning: Boolean,
    onAction: (TrackerAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isRunTrackable) {
            ToggleRunButton(
                isRunActive = isRunActive,
                onClick = {
                    onAction(TrackerAction.OnToggleRunClick)
                }
            )
            if (!isRunActive && hasStartedRunning) {
                FilledTonalIconButton(
                    onClick = {
                        onAction(TrackerAction.OnFinishRunClick)
                    },
                    colors = IconButtonDefaults.filledTonalIconButtonColors(
                        contentColor = MaterialTheme.colorScheme.onBackground
                    )
                ) {
                    Icon(
                        imageVector = FinishIcon,
                        contentDescription = stringResource(R.string.finish_run)
                    )
                }
            }
        } else {
            Text(
                text = stringResource(R.string.open_active_run_screen),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun ToggleRunButton(
    isRunActive: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedIconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        if (isRunActive) {
            Icon(
                imageVector = PauseIcon,
                contentDescription = stringResource(R.string.pause_run),
                tint = MaterialTheme.colorScheme.onBackground
            )
        } else {
            Icon(
                imageVector = StartIcon,
                contentDescription = stringResource(R.string.start_run),
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun HeartRateDataCard(
    canTrackRate: Boolean,
    formattedHeartRate: String,
    modifier: Modifier = Modifier
) {
    RunDataCard(
        title = stringResource(R.string.heart_rate),
        value = if (canTrackRate) {
            formattedHeartRate
        } else {
            stringResource(R.string.unsupported)
        },
        valueTextColor = if (canTrackRate) {
            MaterialTheme.colorScheme.onSurface
        } else {
            MaterialTheme.colorScheme.error
        },
        modifier = modifier
    )
}

@Composable
private fun DisconnectedState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = ExclamationMarkIcon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.conect_your_phone),
            textAlign = TextAlign.Center
        )
    }
}

@WearPreviewDevices
@Preview(device = WearDevices.SQUARE)
@Composable
private fun TrackerScreenRootScreenPreview() {
    RunstrackerWearTheme {
        TrackerScreenRootScreen(
            state = TrackerState(
                isConnectedPhoneNearby = true,
                isRunActive = true,
                isTrackable = true,
                hasStartedRunning = true,
                canTrackHeartRate = false,
                heartRate = 120
            ),
            onAction = {}
        )
    }
}