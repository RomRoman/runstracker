package com.roko.run.presentation.runs_overview

import com.roko.run.presentation.runs_overview.model.RunUi

data class RunsOverviewState(
    val runs: List<RunUi> = emptyList(),
    val isRefreshing: Boolean = false
)