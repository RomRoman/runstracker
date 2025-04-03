package com.roko.core.domain

import kotlinx.coroutines.flow.Flow

interface InternetConnectivityObserver {
    val isConnected: Flow<Boolean>
}