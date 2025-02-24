package com.roko.core.presentation.ui

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

sealed interface UiText {
    data class DynamicString(val value: String): UiText

    class StringResource(
        @StringRes val stringId: Int,
        val args: Array<Any> = arrayOf()
    ): UiText

    @Composable
    fun asString(): String = when(this) {
            is DynamicString -> value
            is StringResource -> stringResource(stringId, *args)
    }

    fun asString(context: Context): String = when(this) {
        is DynamicString -> value
        is StringResource -> context.getString(stringId, *args)
    }

}