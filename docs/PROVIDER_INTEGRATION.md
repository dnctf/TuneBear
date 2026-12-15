# TuneBear Provider Integration Framework

## Objective

TuneBear uses one provider-neutral application contract with isolated adapters for each music service. The local Media3 player remains responsible for local media. A remote provider may own its playback session and may not expose playable audio to TuneBear.

## Framework files

- provider/ProviderModels.kt: normalized track, capability, playback-state and result models.
- provider/MusicProvider.kt: adapter contract.
- provider/ProviderRegistry.kt: provider registration and lookup.
- provider/auth/Pkce.kt: OAuth 2.0 PKCE S256 and state generation.
- provider/auth/TokenVault.kt: AES-GCM token storage using Android Keystore.

This is a framework foundation, not a completed provider integration. No provider credentials, SDK binaries, or real account flows are included yet.

## Adapter contract

Each provider declares catalog search, user library, playlist read/write, remote playback control, in-app streaming, and offline playback capabilities independently. The UI must use these capabilities rather than assuming all services support the same operations. Every track retains its provider ID and provider-native track ID so identifiers from different services are never conflated.

## Provider notes (official documentation checked 2026-12-15)

### Spotify

The official Android App Remote SDK communicates with the installed Spotify app. It can read current-track metadata and issue playback commands/start tracks, but it is not a standalone TuneBear audio decoder. The user must authorize remote control; Spotify handles playback. Spotify documents the Android SDK as beta and says streaming applications may not be commercial. Treat this as a remote-control adapter, not unrestricted in-app streaming.

Docs: https://developer.spotify.com/personal/documentation/android and https://developer.spotify.com/personal/documentation/android/tutorials/getting-started

### SoundCloud

The official API supports OAuth 2.1 Authorization Code with PKCE. Its API guide documents track and playlist playback through the Widget API or stream URLs, with attribution requirements for custom playback. Stream access and availability must be checked per item. Refresh tokens are single-use, so refresh-token rotation must be handled carefully.

Docs: https://developers.soundcloud.com/docs/api/

### Apple Music

Apple's current developer documentation describes MusicKit support for Android as well as catalog and personal-library APIs. It is a candidate for a dedicated Android adapter, subject to current SDK setup, subscription/authorization checks, and licensing constraints. Keep it isolated from Media3 unless the official SDK explicitly supports handing off playable media.

Docs: https://developer.apple.com/documentation/technologyoverviews/audio-and-music and https://developer.apple.com/documentation/applemusicapi

### YouTube / YouTube Music

Do not implement a custom audio extractor or use unofficial YouTube Music endpoints. YouTube API policies prohibit downloading, caching, or enabling offline playback of audiovisual content without prior written approval. Treat YouTube as unsupported for direct audio playback unless Google provides an official product/API and permissions suitable for this use case. A normal YouTube link/deep link can be considered separately.

Policy: https://developers.google.com/youtube/terms/developer-policies/

## Security requirements

- Register each provider client ID through a documented app configuration process.
- Never commit client secrets, private keys, access tokens, or refresh tokens.
- Use Authorization Code + PKCE for public native clients where supported.
- Validate OAuth state and redirect URI.
- Encrypt persisted tokens with Android Keystore-backed AES-GCM.
- Respect refresh-token rotation and clear tokens on disconnect.
- Do not log authorization headers, tokens, stream URLs, or private user-library data.

## Deferred work

Real provider adapters and credentials; token refresh coordinator; MediaController client wiring; provider-specific attribution UI; unified search and queue; real-device and real-account test coverage.
