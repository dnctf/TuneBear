package com.dnctf.tunebear.provider

data class ProviderCapabilities(
    val catalogSearch: Boolean = false,
    val userLibrary: Boolean = false,
    val playlistRead: Boolean = false,
    val playlistWrite: Boolean = false,
    val remotePlaybackControl: Boolean = false,
    val inAppStreaming: Boolean = false,
    val offlinePlayback: Boolean = false,
    val externalAppHandoff: Boolean = false
)

data class MusicTrack(
    val providerId: String,
    val providerTrackId: String,
    val title: String,
    val artists: List<String> = emptyList(),
    val albumTitle: String? = null,
    val artworkUrl: String? = null,
    val durationMs: Long? = null,
    val canonicalUrl: String? = null,
    val isPlayable: Boolean = false
)

data class ProviderPlaybackState(
    val track: MusicTrack? = null,
    val isPlaying: Boolean = false,
    val positionMs: Long = 0,
    val durationMs: Long? = null
)

sealed interface ProviderResult<out T> {
    data class Success<T>(val value: T) : ProviderResult<T>
    data class Failure(val code: String, val message: String, val retryable: Boolean = false) : ProviderResult<Nothing>
}
