package com.roko.core.domain

import kotlinx.coroutines.flow.Flow

interface InternetConnectivityObserver {
    fun isNetworkAvailable(): Boolean
    val isConnected: Flow<Boolean>
}