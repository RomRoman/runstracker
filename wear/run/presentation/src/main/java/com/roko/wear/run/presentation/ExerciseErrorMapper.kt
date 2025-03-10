package com.roko.wear.run.presentation

import com.roko.core.presentation.ui.UiText
import com.roko.wear.run.domain.ExerciseError

fun ExerciseError.toUiText(): UiText? = when(this) {
    ExerciseError.ONGOING_OWN_EXERCISE,
    ExerciseError.ONGOING_OTHER_EXERCISE -> UiText.StringResource(R.string.error_ongoing_exercise)
    ExerciseError.EXERCISE_ALREADY_ENDED -> UiText.StringResource(R.string.error_exercise_ended)
    ExerciseError.UNKNOWN -> UiText.StringResource(com.roko.core.presentation.ui.R.string.error_unknown)
    ExerciseError.TRACKING_NOT_SUPPORTED -> null

}