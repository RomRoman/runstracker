@file:OptIn(ExperimentalMaterial3Api::class)

package com.roko.run.presentation.runs_overview

import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
import org.koin.androidx.compose.koinViewModel

@Composable
fun RunsOverviewScreenRoot(
    onStartRunClick: () -> Unit,
    viewModel: RunsOverviewViewModel = koinViewModel()
) {
    RunsOverviewScreen(
        onAction = { action ->
            when(action) {
                RunsOverviewAction.OnStartRunClick -> onStartRunClick()
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
private fun RunsOverviewScreen(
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

    }
}

@Preview
@Composable
private fun RunsOverviewScreenPreview() {
     RunsTrackerTheme{
        RunsOverviewScreen(
            onAction = {}
        )
    }
}