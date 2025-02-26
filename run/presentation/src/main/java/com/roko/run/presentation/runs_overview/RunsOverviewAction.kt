package com.roko.run.presentation.runs_overview

sealed interface RunsOverviewAction {
    data object OnStartRunClick: RunsOverviewAction
    data object OnLogoutClick: RunsOverviewAction
    data object OnAnalyticsClick: RunsOverviewAction
}