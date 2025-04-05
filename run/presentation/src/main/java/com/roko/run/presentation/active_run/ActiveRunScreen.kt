package com.roko.run.presentation.active_run

import android.Manifest
import android.content.Context
import android.graphics.Bitmap
import android.os.Build
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.roko.core.presentation.designsystem.RunsTrackerTheme
import com.roko.core.presentation.designsystem.StartIcon
import com.roko.core.presentation.designsystem.StopIcon
import com.roko.core.presentation.designsystem.components.RunstrackerActionButton
import com.roko.core.presentation.designsystem.components.RunstrackerDialog
import com.roko.core.presentation.designsystem.components.RunstrackerFloatingActionButton
import com.roko.core.presentation.designsystem.components.RunstrackerOutlinedActionButton
import com.roko.core.presentation.designsystem.components.RunstrackerScaffold
import com.roko.core.presentation.designsystem.components.RunstrackerToolbar
import com.roko.core.presentation.ui.ObserveAsEvents
import com.roko.run.presentation.R
import com.roko.run.presentation.active_run.components.RunDataCard
import com.roko.run.presentation.active_run.map.TrackerMap
import com.roko.core.notification.ActiveRunService
import com.roko.run.presentation.util.hasLocationPermission
import com.roko.run.presentation.util.hasNotificationPermission
import com.roko.run.presentation.util.shouldShowLocationPermissionRational
import com.roko.run.presentation.util.shouldShowNotificationPermissionRational
import org.koin.androidx.compose.koinViewModel
import java.io.ByteArrayOutputStream

@Composable
fun ActiveRunScreenRoot(
    onFinished: () -> Unit,
    onBackClicked: () -> Unit,
    onServiceToggle: (isServiceRunning: Boolean) -> Unit,
    viewModel: ActiveRunViewModel = koinViewModel()
) {

    val context = LocalContext.current
    ObserveAsEvents(flow = viewModel.events) { event ->
        when(event) {
            is ActiveRunEvent.Error -> {
                Toast.makeText(
                    context,
                    event.error.asString(context),
                    Toast.LENGTH_LONG
                ).show()
            }
            ActiveRunEvent.RunSaved -> onFinished()
        }
    }

    ActiveRunScreen(
        state = viewModel.state,
        onServiceToggle = onServiceToggle,
        onAction = { action ->
            when(action) {
                ActiveRunAction.OnBackClick -> {
                    if (!viewModel.state.hasStartedRunning) {
                        onBackClicked()
                    }
                }
                else -> Unit
            }
            viewModel.onAction(action)

        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ActiveRunScreen(
    state: ActiveRunState,
    onServiceToggle: (isServiceRunning: Boolean) -> Unit,
    onAction: (ActiveRunAction) -> Unit
) {
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { perms ->
        val hasCourseLocationPermission = perms[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        val hasFineLocationPermission = perms[Manifest.permission.ACCESS_FINE_LOCATION] == true
        val hasNotificationPermission = if (Build.VERSION.SDK_INT >= 33) {
            perms[Manifest.permission.POST_NOTIFICATIONS] == true
        } else true

        val activity = context as ComponentActivity
        val shouldShowLocationRationale = activity.shouldShowLocationPermissionRational()
        val shouldShowNotificationRationale = activity.shouldShowNotificationPermissionRational()

        onAction(
            ActiveRunAction.SubmitLocationPermissionInfo(
                acceptedLocationPermission = hasCourseLocationPermission && hasFineLocationPermission,
                showLocationRationale = shouldShowLocationRationale
            )
        )

        onAction(
            ActiveRunAction.SubmitNotificationPermissionInfo(
                acceptedNotificationPermission = hasNotificationPermission,
                showNotificationRationale = shouldShowNotificationRationale
            )
        )

    }
    LaunchedEffect(true) {
        val activity = context as ComponentActivity
        val shouldShowLocationRationale = activity.shouldShowLocationPermissionRational()
        val shouldShowNotificationRationale = activity.shouldShowNotificationPermissionRational()

        onAction(
            ActiveRunAction.SubmitLocationPermissionInfo(
                acceptedLocationPermission = context.hasLocationPermission(),
                showLocationRationale = shouldShowLocationRationale
            )
        )

        onAction(
            ActiveRunAction.SubmitNotificationPermissionInfo(
                acceptedNotificationPermission = context.hasNotificationPermission(),
                showNotificationRationale = shouldShowNotificationRationale
            )
        )

        if (!shouldShowLocationRationale && !shouldShowNotificationRationale) {
            permissionLauncher.requestAppPermissions(context)
        }

    }

    LaunchedEffect(key1 = state.isRunFinished) {
        if (state.isRunFinished) {
            onServiceToggle(false)
        }
    }

    val isServiceActive by ActiveRunService.isServiceActive.collectAsStateWithLifecycle()
    LaunchedEffect(key1 = state.shouldTrack, key2 = isServiceActive) {
        if (context.hasLocationPermission() && state.shouldTrack && !isServiceActive) {
            onServiceToggle(true)
        }
    }

    RunstrackerScaffold(
        withGradient = false,
        topAppBar = {
            RunstrackerToolbar(
                showBackButton = true,
                title = stringResource(R.string.active_run),
                onBackClick = {
                    onAction(ActiveRunAction.OnBackClick)
                },
            )
        },
        floatingActionButton = {
            RunstrackerFloatingActionButton(
                icon = if(state.shouldTrack) {
                    StopIcon
                } else {
                    StartIcon
                },
                onClick = {
                    onAction(ActiveRunAction.OnToggleRunClick)
                },
                iconSize = 20.dp,
                contentDescription = if(state.shouldTrack) {
                    stringResource(R.string.pause)
                } else {
                    stringResource(R.string.start_run)
                }
            )
        }
    ) {  padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
        ) {

            TrackerMap(
                isRunFinished = state.isRunFinished,
                currentLocation = state.currentLocation,
                locations = state.runData.locations,
                onSnapshot = { bmp ->
                    val stream = ByteArrayOutputStream()
                    stream.use {
                        bmp.compress(
                            Bitmap.CompressFormat.JPEG,
                            80,
                            it
                        )
                    }
                    onAction(ActiveRunAction.OnRunProcess(stream.toByteArray()))
                },
                modifier = Modifier.fillMaxSize()
            )

            RunDataCard(
                elapsedTime = state.elapsedTime,
                isConnectedToInternet = state.isConnectedToInternet,
                runData = state.runData,
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxWidth()
            )
        }
    }

    if (!state.shouldTrack && state.hasStartedRunning) {
        RunstrackerDialog(
            title = stringResource(R.string.running_is_paused),
            onDismiss = { onAction(ActiveRunAction.OnResumeRunClick) },
            description = stringResource(R.string.resume_or_finish_run),
            primaryButton = {
                RunstrackerActionButton(
                    text = stringResource(R.string.resume),
                    isLoading = false,
                    onClick = {
                        onAction(ActiveRunAction.OnResumeRunClick)
                    },
                    modifier = Modifier.weight(1f)
                )
            },
            secondaryButton = {
                RunstrackerOutlinedActionButton(
                    text = stringResource(R.string.finish),
                    isLoading = state.isSavingRun,
                    onClick = {
                        onAction(ActiveRunAction.OnFinishRunClick)
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        )
    }

    if (state.showLocationRational || state.showNotificationRational) {
        RunstrackerDialog(
            title = stringResource(R.string.permission_required),
            onDismiss = { /* Normal dismissing not allowed here */ },
            description = when {
                state.showLocationRational && state.showNotificationRational -> {
                    stringResource(R.string.location_and_notification_rationale)
                }
                state.showLocationRational -> {
                    stringResource(R.string.location_rationale)
                }
                else -> {
                    stringResource(R.string.notification_rationale)
                }
            },
            primaryButton = {
                RunstrackerOutlinedActionButton(
                    text = stringResource(R.string.okay),
                    isLoading = false,
                    onClick = {
                        onAction(ActiveRunAction.DismissRationalDialog)
                        permissionLauncher.requestAppPermissions(context)
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

        )
    }

}

private fun ActivityResultLauncher<Array<String>>.requestAppPermissions(
    context: Context
) {
    val hasLocationPermission = context.hasLocationPermission()
    val hasNotificationPermission = context.hasNotificationPermission()

    val locationPermission = arrayOf(
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.ACCESS_FINE_LOCATION,
    )

    val notificationPermission = if (Build.VERSION.SDK_INT >= 33) {
        arrayOf(Manifest.permission.POST_NOTIFICATIONS)
    } else arrayOf()

    when {
        !hasLocationPermission && !hasNotificationPermission -> {
            launch(locationPermission + notificationPermission)
        }
        !hasLocationPermission -> launch(locationPermission)
        !hasNotificationPermission -> launch(notificationPermission)
    }

}

@Preview
@Composable
private fun ActiveRunScreenPreview() {
    RunsTrackerTheme {
        ActiveRunScreen(
            state = ActiveRunState(),
            onServiceToggle = {},
            onAction = {}
        )
    }
}