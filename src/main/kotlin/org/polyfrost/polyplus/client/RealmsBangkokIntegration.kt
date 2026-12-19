package org.polyfrost.polyplus.client

import net.fabricmc.loader.api.FabricLoader
import java.time.ZoneId
import java.time.ZonedDateTime

internal object RealmsBangkokIntegration {
    private const val ONECLIENT_MOD_ID = "realmsbangkokclient"

    const val SERVER_NAME = "RealmsBangkok"
    const val SERVER_ADDRESS = "play.realmsbangkok.com"
    val PUBLIC_OPEN_AT: ZonedDateTime = ZonedDateTime.of(2026, 12, 20, 23, 59, 0, 0, ZoneId.of("Asia/Bangkok"))
    const val PUBLIC_OPEN_LABEL = "Public open soon • Unlocks 20 Dec 2026, 23:59 GMT+7"

    val dedicatedClientInstalled: Boolean by lazy {
        FabricLoader.getInstance().isModLoaded(ONECLIENT_MOD_ID)
    }

    private val cosmeticsApiAvailable = false
    private val newsSourceAvailable = false

    fun isPublicOpen(now: ZonedDateTime = ZonedDateTime.now(PUBLIC_OPEN_AT.zone)): Boolean = !now.isBefore(PUBLIC_OPEN_AT)

    val wardrobeAvailable: Boolean
        get() = cosmeticsApiAvailable

    val newsAvailable: Boolean
        get() = newsSourceAvailable

    const val COSMETICS_UNAVAILABLE = "Not available: the RealmsBangkok cosmetics API is not implemented."
    const val NEWS_UNAVAILABLE = "Not available: a compatible RealmsBangkok news source is not implemented."
    const val MARKETPLACE_UNAVAILABLE = "Marketplace is unavailable in this instance. Please refer to the original client."
}
