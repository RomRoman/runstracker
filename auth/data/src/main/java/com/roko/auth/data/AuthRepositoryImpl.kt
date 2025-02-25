package com.roko.auth.data

import com.roko.auth.domain.AuthRepository
import com.roko.core.data.networking.post
import com.roko.core.domain.util.DataError
import com.roko.core.domain.util.EmptyResult
import io.ktor.client.HttpClient

class AuthRepositoryImpl(
    private val httpClient: HttpClient
): AuthRepository {

    override suspend fun register(email: String, password: String): EmptyResult<DataError.Network> =
        httpClient.post<RegisterRequest, Unit>(
            route = "/register",
            body = RegisterRequest(
                email = email,
                password = password
            )
        )
}