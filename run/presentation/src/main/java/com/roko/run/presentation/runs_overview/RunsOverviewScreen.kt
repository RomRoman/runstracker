@file:OptIn(ExperimentalMaterial3Api::class)

package com.roko.run.presentation.runs_overview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.roko.core.presentation.designsystem.AnalyticsIcon
import com.roko.core.presentation.designsystem.LogoIcon
import com.roko.core.presentation.designsystem.LogoutIcon
import com.roko.core.presentation.designsystem.RunIcon
import com.roko.core.presentation.designsystem.RunsTrackerTheme
import com.roko.core.presentation.designsystem.components.RunstrackerFloatingActionButton
import com.roko.core.presentation.designsystem.components.RunstrackerScaffold
import com.roko.core.presentation.designsystem.components.RunstrackerToolbar
import com.roko.core.presentation.designsystem.components.util.DropDownItem
import com.roko.run.presentation.R
import com.roko.run.presentation.runs_overview.componens.RunListItem
import org.koin.androidx.compose.koinViewModel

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
            when(action) {
                RunsOverviewAction.OnAnalyticsClick -> onAnalyticsClick()
                RunsOverviewAction.OnStartRunClick -> onStartRunClick()
                RunsOverviewAction.OnLogoutClick -> onLogoutClick()
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
private fun RunsOverviewScreen(
    state: RunsOverviewState,
    onAction: (RunsOverviewAction) -> Unit
) {
    val topAppBarState = rememberTopAppBarState()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(
        state = topAppBarState
    )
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
                onMenuItemClick = {index ->
                    when(index) {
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
            RunstrackerFloatingActionButton(
                icon = RunIcon,
                onClick = {
                    onAction(RunsOverviewAction.OnStartRunClick)
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection)
                .padding(horizontal = 16.dp),
            contentPadding = padding,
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
                    modifier = Modifier.animateItem()
                )
            }
        }
    }
}

@Preview
@Composable
private fun RunsOverviewScreenPreview() {
     RunsTrackerTheme{
        RunsOverviewScreen(
            state = RunsOverviewState(),
            onAction = {}
        )
    }
}