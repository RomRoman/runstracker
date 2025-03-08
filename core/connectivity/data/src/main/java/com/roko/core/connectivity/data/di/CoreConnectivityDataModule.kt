package com.roko.core.connectivity.data.di

import com.google.android.gms.wearable.CapabilityClient
import com.google.android.gms.wearable.MessageClient
import com.google.android.gms.wearable.Wearable
import com.roko.core.connectivity.data.WearNodeDiscovery
import com.roko.core.connectivity.data.messaging.WearMessagingClient
import com.roko.core.connectivity.domain.NodeDiscovery
import com.roko.core.connectivity.domain.messaging.MessagingClient
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val coreConnectivityDataModule = module {

    single<MessageClient> {
        Wearable.getMessageClient(androidContext())
    }

    single<CapabilityClient>{
        Wearable.getCapabilityClient(androidContext())
    }

    singleOf(::WearNodeDiscovery).bind<NodeDiscovery>()
    singleOf(::WearMessagingClient).bind<MessagingClient>()
}