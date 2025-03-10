package com.roko.core.connectivity.data

import com.google.android.gms.wearable.Node
import com.roko.core.connectivity.domain.DeviceNode

fun Node.toDeviceNode() = DeviceNode(
    id = id,
    displayName = displayName,
    isNearby = isNearby
)