package com.roko.auth.domain

class UserDataValidator(
    private val patternValidator: PatternValidator
) {

    fun isValidEmail(email: String): Boolean = patternValidator.matches(email.trim())

    fun validatePassword(password: String) = PasswordValidationState(
        hasMinLength = password.length >= MIN_PASSWORD_LENGTH,
        hasNumber = password.any { it.isDigit() },
        hasLowerCaseCharacter = password.any { it.isLowerCase() },
        hasUpperCaseCharacter = password.any { it.isUpperCase() }
    )

    companion object {
        const val MIN_PASSWORD_LENGTH = 9
    }
}