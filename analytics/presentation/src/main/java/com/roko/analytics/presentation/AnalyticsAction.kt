package com.roko.analytics.presentation

sealed interface AnalyticsAction {
    data object OnBackClicked: AnalyticsAction
}