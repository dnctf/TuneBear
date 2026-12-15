# Architecture

## Current implementation
- Android/Kotlin: Activity lifecycle, Jetpack Compose UI, Media3 ExoPlayer, MediaSessionService.
- Rust: small JNI core used to verify the native ARM64 integration.
- Playback service: owns ExoPlayer and exposes a MediaSession independently of the Activity lifecycle. No media item, source, catalog, or provider is connected yet.

## Phase 2 boundary
The Android process can create a Media3 player and MediaSession inside `TuneBearPlaybackService`. This establishes the service/session boundary; it is not yet an end-to-end playback feature. A controller connection, media item pipeline, audio focus validation, notification controls, and lifecycle tests remain to be implemented and verified.

## Ownership
- Android/Kotlin: Activity lifecycle, permissions, media session/service, audio focus, notifications, SAF, and platform playback integration.
- Rust: provider-independent domain logic and CPU/data-heavy components where native code provides a measurable benefit.
- Provider adapters: isolated behind capability-aware interfaces; no provider is selected until API terms and playback/download rights are reviewed.

## Planned module contracts
- `catalog_engine`: normalized artist/album/track metadata and pagination.
- `provider_engine`: provider capabilities, auth state, catalog/playback entitlement declarations.
- `streaming_engine`: authorized stream descriptors, retry/backoff, cancellation, network policy.
- `audio_engine`: Rust-side audio processing only if justified; Android Media3 remains the initial output/playback owner.
- `offline_engine`: entitlement-gated download jobs and integrity metadata.
- `storage_engine`: migrations and durable metadata/cache index.
- `tunebear_core`: orchestration and stable FFI surface.

These modules are planned, not implemented.
