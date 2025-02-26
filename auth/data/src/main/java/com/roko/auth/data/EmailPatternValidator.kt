package com.roko.auth.data

import android.util.Patterns
import com.roko.auth.domain.PatternValidator

object EmailPatternValidator: PatternValidator {

    override fun matches(value: String) = Patterns.EMAIL_ADDRESS.matcher(value).matches()
}