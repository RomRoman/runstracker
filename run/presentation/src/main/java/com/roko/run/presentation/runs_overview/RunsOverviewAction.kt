package com.roko.run.presentation.runs_overview

import com.roko.run.presentation.runs_overview.model.RunUi

sealed interface RunsOverviewAction {
    data object OnStartRunClick: RunsOverviewAction
    data object OnLogoutClick: RunsOverviewAction
    data object OnAnalyticsClick: RunsOverviewAction
    data class DeleteRun(val runUi: RunUi): RunsOverviewAction
}