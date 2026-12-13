package org.polyfrost.polyplus.client

import net.fabricmc.loader.api.FabricLoader

internal object RealmsBangkokIntegration {
    private const val ONECLIENT_MOD_ID = "realmsbangkokclient"

    const val SERVER_NAME = "RealmsBangkok"
    const val SERVER_ADDRESS = "play.realmsbangkok.com"

    val dedicatedClientInstalled: Boolean by lazy {
        FabricLoader.getInstance().isModLoaded(ONECLIENT_MOD_ID)
    }

    private val cosmeticsApiAvailable = false
    private val newsSourceAvailable = false

    val wardrobeAvailable: Boolean
        get() = cosmeticsApiAvailable

    val newsAvailable: Boolean
        get() = newsSourceAvailable

    const val COSMETICS_UNAVAILABLE = "Not available: the RealmsBangkok cosmetics API is not implemented."
    const val NEWS_UNAVAILABLE = "Not available: a compatible RealmsBangkok news source is not implemented."
    const val MARKETPLACE_UNAVAILABLE = "Marketplace is unavailable in this instance. Please refer to the original client."
}
