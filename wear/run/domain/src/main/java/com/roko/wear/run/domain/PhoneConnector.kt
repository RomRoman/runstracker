package com.roko.wear.run.domain

import com.roko.core.connectivity.domain.DeviceNode
import com.roko.core.connectivity.domain.messaging.MessagingAction
import com.roko.core.connectivity.domain.messaging.MessagingError
import com.roko.core.domain.util.EmptyResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface PhoneConnector {
    val connectedNode: StateFlow<DeviceNode?>
    val messagingActions: Flow<MessagingAction>

    suspend fun sendActionToPhone(action: MessagingAction): EmptyResult<MessagingError>
}