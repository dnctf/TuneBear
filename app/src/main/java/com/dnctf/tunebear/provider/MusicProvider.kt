package com.dnctf.tunebear.provider

import android.app.Activity

/**
 * Adapter contract for a music service.
 * Implementations must use official APIs/SDKs and honor playback, attribution,
 * caching, and account-tier restrictions.
 */
interface MusicProvider {
    val id: String
    val displayName: String
    val capabilities: ProviderCapabilities

    suspend fun connect(activity: Activity): ProviderResult<Unit>
    suspend fun disconnect(): ProviderResult<Unit>
    suspend fun search(query: String, limit: Int = 25): ProviderResult<List<MusicTrack>>
    suspend fun getPlaybackState(): ProviderResult<ProviderPlaybackState>
    suspend fun play(track: MusicTrack): ProviderResult<Unit>
    suspend fun pause(): ProviderResult<Unit>
    suspend fun resume(): ProviderResult<Unit>
    suspend fun seekTo(positionMs: Long): ProviderResult<Unit>
}
