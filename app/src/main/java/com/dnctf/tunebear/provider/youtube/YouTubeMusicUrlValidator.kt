package com.dnctf.tunebear.provider.youtube

import java.net.URI
import java.util.Locale

/**
 * Validates user-supplied YouTube Music/YouTube links before external handoff.
 *
 * Only HTTPS links on exact, known YouTube-owned public hostnames are accepted.
 * This validates destination identity; it does not validate video availability.
 */
object YouTubeMusicUrlValidator {
    private val allowedHosts = setOf(
        "music.youtube.com",
        "youtube.com",
        "www.youtube.com",
        "m.youtube.com",
        "youtu.be"
    )

    /**
     * Returns a normalized URI when the input is an allowed HTTPS destination,
     * otherwise null. Input is deliberately not trimmed or repaired.
     */
    fun validate(rawUrl: String): URI? {
        if (rawUrl.isEmpty() || rawUrl.length > 4096) return null
        if (rawUrl.any { it.isWhitespace() || it.isISOControl() || it == '\\' }) return null

        val uri = runCatching { URI(rawUrl) }.getOrNull() ?: return null
        if (!uri.isAbsolute || uri.isOpaque) return null
        if (!uri.scheme.equals("https", ignoreCase = true)) return null
        if (uri.rawUserInfo != null) return null
        if (uri.port != -1 && uri.port != 443) return null

        val host = uri.host?.lowercase(Locale.ROOT) ?: return null
        if (host !in allowedHosts) return null

        return uri
    }
}
