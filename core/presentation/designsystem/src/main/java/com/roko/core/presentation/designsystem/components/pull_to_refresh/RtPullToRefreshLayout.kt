@file:OptIn(ExperimentalMaterial3Api::class)

package com.roko.core.presentation.designsystem.components.pull_to_refresh

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun RtPullToRefreshLayout(
    pullToRefreshState: PullToRefreshState,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    threshold: Dp = refreshTriggeredThreshold,
    pullToRefreshIndicator: (@Composable () -> Unit)? = null,
    content: @Composable () -> Unit,
) {

    Column(
        modifier = modifier
            .pullToRefresh(
                state = pullToRefreshState,
                onRefresh = onRefresh,
                isRefreshing = isRefreshing
            )
    ) {
        if (pullToRefreshIndicator == null) {
            RtPullToRefreshIndicator(
                state = pullToRefreshState,
                isRefreshing = isRefreshing,
                threshold = threshold,
            )
        } else {
            pullToRefreshIndicator()
        }
        content()
    }
}

private val refreshTriggeredThreshold = 80.dp