package com.roko.run.presentation.active_run

import com.roko.core.presentation.ui.UiText

sealed interface ActiveRunEvent {
    data class Error(val error: UiText): ActiveRunAction
    data object RunSaved: ActiveRunEvent
}