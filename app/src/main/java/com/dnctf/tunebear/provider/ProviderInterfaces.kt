package com.dnctf.tunebear.provider

import android.app.Activity
import android.content.Context

/** Optional catalog capability. Implement only when an official API permits it. */
interface CatalogSearchProvider : MusicProvider {
    suspend fun search(query: String, limit: Int = 25): ProviderResult<List<MusicTrack>>
}

/** Controls playback owned by a provider app or an explicitly permitted SDK. */
interface RemotePlaybackProvider : MusicProvider {
    suspend fun connect(activity: Activity): ProviderResult<Unit>
    suspend fun disconnect(): ProviderResult<Unit>
    suspend fun getPlaybackState(): ProviderResult<ProviderPlaybackState>
    suspend fun play(track: MusicTrack): ProviderResult<Unit>
    suspend fun pause(): ProviderResult<Unit>
    suspend fun resume(): ProviderResult<Unit>
    suspend fun seekTo(positionMs: Long): ProviderResult<Unit>
}

/**
 * Opens a provider-owned destination. This does not imply TuneBear can observe
 * playback state or control the external player.
 */
interface ExternalLinkProvider : MusicProvider {
    fun openExternal(context: Context, rawUrl: String): ProviderResult<Unit>
}
