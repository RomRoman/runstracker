@file:OptIn(ExperimentalMaterial3Api::class)

package com.roko.run.presentation.runs_overview

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.roko.core.domain.location.Location
import com.roko.core.domain.run.Run
import com.roko.core.presentation.designsystem.AnalyticsIcon
import com.roko.core.presentation.designsystem.LogoIcon
import com.roko.core.presentation.designsystem.LogoutIcon
import com.roko.core.presentation.designsystem.RunIcon
import com.roko.core.presentation.designsystem.RunsTrackerTheme
import com.roko.core.presentation.designsystem.components.RunstrackerFloatingActionButton
import com.roko.core.presentation.designsystem.components.RunstrackerScaffold
import com.roko.core.presentation.designsystem.components.RunstrackerToolbar
import com.roko.core.presentation.designsystem.components.pull_to_refresh.RtPullToRefreshLayout
import com.roko.core.presentation.designsystem.components.util.DropDownItem
import com.roko.run.presentation.R
import com.roko.run.presentation.runs_overview.componens.RunListItem
import com.roko.run.presentation.runs_overview.mappers.toRunUi
import org.koin.androidx.compose.koinViewModel
import java.time.ZonedDateTime
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

@Composable
fun RunsOverviewScreenRoot(
    onStartRunClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onAnalyticsClick: () -> Unit,
    viewModel: RunsOverviewViewModel = koinViewModel()
) {

    RunsOverviewScreen(
        state = viewModel.state,
        onAction = { action ->
            when (action) {
                RunsOverviewAction.OnAnalyticsClick -> onAnalyticsClick()
                RunsOverviewAction.OnStartRunClick -> onStartRunClick()
                RunsOverviewAction.OnLogoutClick -> onLogoutClick()
                else -> Unit
            }
            viewModel.onAction(action)
        },
        onRefresh = viewModel::onRefresh,
        getAddress = { location ->
            viewModel.getLocationAddress(location)
        }
    )
}

@Composable
private fun RunsOverviewScreen(
    state: RunsOverviewState,
    onAction: (RunsOverviewAction) -> Unit,
    onRefresh: () -> Unit,
    getAddress: suspend (location: Location) -> String?
) {
    val topAppBarState = rememberTopAppBarState()
    val refreshState = rememberPullToRefreshState()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(
        state = topAppBarState
    )

    var isFabVisible by remember { mutableStateOf(true) }

    val fabScrollConnection = remember { object : NestedScrollConnection {
        override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
            isFabVisible = if (available.y > 0) true
            else if (available.y < 0) false
            else isFabVisible
            return super.onPreScroll(available, source)
        }
    } }

    RunstrackerScaffold(
        topAppBar = {
            RunstrackerToolbar(
                showBackButton = false,
                title = stringResource(R.string.app_name),
                scrollBehavior = scrollBehavior,
                menuItems = listOf(
                    DropDownItem(
                        icon = AnalyticsIcon,
                        title = stringResource(R.string.analytics)
                    ),
                    DropDownItem(
                        icon = LogoutIcon,
                        title = stringResource(R.string.logout)
                    ),
                ),
                onMenuItemClick = { index ->
                    when (index) {
                        0 -> onAction(RunsOverviewAction.OnAnalyticsClick)
                        1 -> onAction(RunsOverviewAction.OnLogoutClick)
                    }

                },
                startContent = {
                    Icon(
                        imageVector = LogoIcon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(30.dp)
                    )
                }
            )
        },
        floatingActionButton = {
            AnimatedVisibility(
                visible = isFabVisible,
                enter = scaleIn(animationSpec = tween(durationMillis = 200)),
                exit = scaleOut(animationSpec = tween(durationMillis = 200))
            ) {
                RunstrackerFloatingActionButton(
                    icon = RunIcon,
                    onClick = {
                        onAction(RunsOverviewAction.OnStartRunClick)
                    },
                )
            }
        },
    ) { padding ->

        val customPadding = PaddingValues(
            top = 16.dp,
            bottom = padding.calculateBottomPadding() + 32.dp,
            start = padding.calculateStartPadding(LocalLayoutDirection.current),
            end = padding.calculateEndPadding(LocalLayoutDirection.current)
        )

        RtPullToRefreshLayout(
            pullToRefreshState = refreshState,
            onRefresh = onRefresh,
            isRefreshing = state.isRefreshing,
            modifier = Modifier
                .padding(top = padding.calculateTopPadding())
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .nestedScroll(scrollBehavior.nestedScrollConnection)
                    .nestedScroll(fabScrollConnection)
                    .padding(horizontal = 16.dp),
                contentPadding = customPadding,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(
                    items = state.runs,
                    key = { it.id }
                ) {
                    RunListItem(
                        runUi = it,
                        onDeleteClick = {
                            onAction(RunsOverviewAction.DeleteRun(it))
                        },
                        getAddress = getAddress,
                        modifier = Modifier.animateItem()
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun RunsOverviewScreenPreview() {
    RunsTrackerTheme {
        RunsOverviewScreen(
            state = RunsOverviewState(
                runs = listOf(
                    Run(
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
                    Run(
                        id = "112",
                        duration = 40.minutes + 26.seconds,
                        dateTimeUtc = ZonedDateTime.now(),
                        distanceMeters = 4041,
                        location = Location(0.0, 0.0),
                        maxSpeedKmh = 13.842,
                        totalElevationMeters = 45,
                        mapPictureUrl = null,
                        avgHeartRate = 116,
                        maxHeartRate = 156,
                        isSynchronized = true
                    ).toRunUi()
                )
            ),
            onAction = {},
            onRefresh = {},
            getAddress = { "Location Address string" }
        )
    }
}