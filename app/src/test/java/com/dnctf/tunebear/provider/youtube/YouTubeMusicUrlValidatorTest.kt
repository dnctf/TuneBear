package com.dnctf.tunebear.provider.youtube

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class YouTubeMusicUrlValidatorTest {
    @Test
    fun acceptsOfficialHttpsHosts() {
        val urls = listOf(
            "https://music.youtube.com/watch?v=abc123",
            "https://www.youtube.com/watch?v=abc123",
            "https://youtube.com/playlist?list=PL123",
            "https://m.youtube.com/watch?v=abc123",
            "https://youtu.be/abc123"
        )

        urls.forEach { assertNotNull("Expected accepted URL: $it", YouTubeMusicUrlValidator.validate(it)) }
    }

    @Test
    fun rejectsNonHttpsAndUnsupportedSchemes() {
        assertNull(YouTubeMusicUrlValidator.validate("http://music.youtube.com/watch?v=x"))
        assertNull(YouTubeMusicUrlValidator.validate("intent://music.youtube.com/watch?v=x"))
        assertNull(YouTubeMusicUrlValidator.validate("javascript:alert(1)"))
    }

    @Test
    fun rejectsLookalikeAndUntrustedHosts() {
        assertNull(YouTubeMusicUrlValidator.validate("https://music.youtube.com.evil.example/watch?v=x"))
        assertNull(YouTubeMusicUrlValidator.validate("https://youtube.com.evil.example/watch?v=x"))
        assertNull(YouTubeMusicUrlValidator.validate("https://example.com/?next=music.youtube.com"))
    }

    @Test
    fun rejectsUserInfoAndUnexpectedPorts() {
        assertNull(YouTubeMusicUrlValidator.validate("https://music.youtube.com@evil.example/watch?v=x"))
        assertNull(YouTubeMusicUrlValidator.validate("https://user:pass@music.youtube.com/watch?v=x"))
        assertNull(YouTubeMusicUrlValidator.validate("https://music.youtube.com:8443/watch?v=x"))
    }

    @Test
    fun rejectsMalformedAndWhitespaceInput() {
        assertNull(YouTubeMusicUrlValidator.validate(""))
        assertNull(YouTubeMusicUrlValidator.validate(" https://music.youtube.com/watch?v=x"))
        assertNull(YouTubeMusicUrlValidator.validate("https://music.youtube.com /watch?v=x"))
        assertNull(YouTubeMusicUrlValidator.validate("https://music.youtube.com\\\\@evil.example"))
        assertNull(YouTubeMusicUrlValidator.validate("https://music.youtube.com/%0A"))
    }

    @Test
    fun preservesTheAcceptedCanonicalUrl() {
        val raw = "https://music.youtube.com/watch?v=abc123&list=PL123"
        assertEquals(raw, YouTubeMusicUrlValidator.validate(raw).toString())
    }
}
