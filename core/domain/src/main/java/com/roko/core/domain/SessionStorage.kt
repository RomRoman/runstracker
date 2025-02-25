package com.roko.core.domain

interface SessionStorage {

    suspend fun get(): AuthInfo?

    suspend fun set(authInfo: AuthInfo?)

}