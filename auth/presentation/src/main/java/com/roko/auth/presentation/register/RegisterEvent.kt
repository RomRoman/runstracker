package com.roko.auth.presentation.register

import com.roko.core.presentation.ui.UiText

sealed interface RegisterEvent {
    data object RegistrationSuccess: RegisterEvent
    data class Error(val message: UiText): RegisterEvent
}