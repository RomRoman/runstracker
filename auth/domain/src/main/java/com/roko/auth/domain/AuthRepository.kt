package com.roko.auth.domain

import com.roko.core.domain.util.DataError
import com.roko.core.domain.util.EmptyResult

interface AuthRepository {

    suspend fun login(email: String, password: String): EmptyResult<DataError.Network>

    suspend fun register(email: String, password: String): EmptyResult<DataError.Network>

}