package org.polyfrost.polyplus.client

import net.fabricmc.loader.api.FabricLoader

internal object RealmsBangkokIntegration {
    private const val ONECLIENT_MOD_ID = "realmsbangkokclient"

    val dedicatedClientInstalled: Boolean by lazy {
        FabricLoader.getInstance().isModLoaded(ONECLIENT_MOD_ID)
    }

    private val cosmeticsApiAvailable = false
    private val newsSourceAvailable = false

    val wardrobeAvailable: Boolean
        get() = !dedicatedClientInstalled || cosmeticsApiAvailable

    val newsAvailable: Boolean
        get() = !dedicatedClientInstalled || newsSourceAvailable

    const val COSMETICS_UNAVAILABLE = "Not available: API limitations prevent the client from retrieving server cosmetics."
    const val NEWS_UNAVAILABLE = "Not available: RealmsBangkok news cannot currently be retrieved."
}
