package com.roko.auth.data

import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val email: String, // same name as API parameter
    val password: String // same name as API parameter
)
