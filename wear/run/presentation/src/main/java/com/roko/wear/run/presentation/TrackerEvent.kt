package com.roko.wear.run.presentation

sealed interface TrackerEvent {
    data object RunFinished: TrackerEvent
}