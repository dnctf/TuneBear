package com.dnctf.tunebear.provider

/**
 * Common identity and capability contract for external music sources.
 * Playback, catalog access, and external handoff are separate optional interfaces.
 */
interface MusicProvider {
    val id: String
    val displayName: String
    val capabilities: ProviderCapabilities
}
