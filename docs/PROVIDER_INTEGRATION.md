# TuneBear Provider Integration Framework

## Priority and scope

The first-party integration targets are strictly:
1. Spotify
2. YouTube Music

SoundCloud and Apple Music are out of the initial roadmap. Do not add their SDKs, credentials, dependencies, or UI until the two priority providers are validated.

TuneBear remains a local-first Android music player. Media3 owns local-file playback. Each external service has an isolated adapter and declares its actual capabilities; the app must not imply that external audio is decoded or streamed by TuneBear when playback is owned by the provider app.

## Framework files

- provider/ProviderModels.kt: normalized track, capability, playback-state and result models.
- provider/MusicProvider.kt: adapter contract.
- provider/ProviderRegistry.kt: provider registration and lookup.
- provider/auth/Pkce.kt: OAuth 2.0 PKCE S256 and state generation.
- provider/auth/TokenVault.kt: AES-GCM token storage using Android Keystore.

This is a framework foundation, not a completed provider integration. No provider credentials, SDK binaries, or real account flows are included yet.

## Provider 1: Spotify

### Supported integration direction

Use the official Spotify Android App Remote SDK to connect TuneBear to the installed Spotify app. The SDK supports current-track metadata, playback state, basic playback commands, and initiating playback by Spotify URI. Spotify remains responsible for audio playback, buffering, audio focus, and its own media session.

Official docs:
- https://developer.spotify.com/personal/documentation/android
- https://developer.spotify.com/business/documentation/android/tutorials/getting-started
- https://developer.spotify.com/personal/documentation/web-api/concepts/scopes

### Implementation requirements

- Register TuneBear in Spotify Developer Dashboard.
- Configure the Android package name, signing certificate fingerprint, client ID, and redirect URI through build configuration; never commit a client secret.
- Require explicit user authorization for the `app-remote-control` scope.
- Detect whether Spotify is installed and provide an install/open fallback.
- Implement connect/disconnect lifecycle, player-state subscription, play/pause/resume/skip, and URI handoff.
- Clearly indicate that playback is occurring in Spotify.
- Test account eligibility and current Spotify developer-mode restrictions before enabling the integration.

### Important limitations

The Android App Remote SDK is documented as beta. Spotify's developer documentation states that streaming applications may not be commercial. This integration is remote control of the Spotify app, not unrestricted in-app streaming or audio extraction. Do not use Spotify content in another audio player.

## Provider 2: YouTube Music

### Supported integration direction

There is no supported public YouTube Music API documented for third-party apps to control the YouTube Music playback engine as a native music player. Therefore, the initial adapter must be a **link and app handoff adapter**, not a stream extractor.

Permitted product behavior to implement:
- Accept a user-provided YouTube Music URL and retain it as an external reference.
- Open the official YouTube Music app or official web destination through Android intents/browser fallback.
- Let the user return to TuneBear; do not claim to know playback state unless an official supported interface provides it.
- Keep YouTube Music entries visually distinct from locally playable tracks.
- Optionally investigate YouTube Data API for allowed metadata/discovery use cases, but keep that separate from playback and verify API policy before release.

Official policy:
- https://developers.google.com/youtube/terms/developer-policies
- https://developers.google.com/youtube/terms/developer-policies-guide

### Prohibited implementation paths

- No unofficial YouTube Music endpoints or reverse-engineered private APIs.
- No scraping or extraction of audio/stream URLs.
- No separating audio from video, downloading, caching, or offline playback of YouTube audiovisual content.
- No background playback through a hidden or substituted player.
- No ad blocking, playback manipulation, or bypass of Premium/account restrictions.

YouTube's API policies explicitly prohibit audio/video separation and background playback through YouTube API clients, and restrict downloading/caching/offline copies without prior written approval.

## Unified adapter contract

Each provider declares catalog search, user library, playlist read/write, remote playback control, in-app streaming, and offline playback capabilities independently. The UI must use these capability flags. Every external item retains provider ID, provider-native ID (when available), title, artist, and canonical URL; identifiers from different services must never be conflated.

For YouTube Music, initial capability flags should be conservative: external link handoff only. Do not expose `play()` as if it starts an in-app stream. A future provider-specific interface may model `openExternal()` separately from audio playback to avoid misrepresenting behavior.

## Security requirements

- Store public client IDs in build configuration; never commit private secrets, access tokens, or refresh tokens.
- Use Authorization Code + PKCE for public native clients where the provider supports it.
- Validate OAuth state and redirect URI.
- Encrypt persisted tokens with Android Keystore-backed AES-GCM.
- Clear credentials on disconnect and handle revocation/expiry.
- Do not log authorization headers, tokens, stream URLs, or private user-library data.
- Request only the minimum permissions required by each provider.

## Deferred work

Spotify SDK integration and real-account test; YouTube Music link-handoff adapter; official API metadata research; provider-specific UI; MediaController client wiring; unified search and queue; real-device test coverage.
