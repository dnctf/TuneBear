# Architecture

## Phase 1 boundary
The Android process loads `libmusic_core.so` and calls one JNI method:
`NativeBridge.nativeCoreVersion()`. The native library returns a stable version string. This is an integration smoke test, not an audio engine.

## Ownership
- Android/Kotlin: Activity lifecycle, UI, permissions, media session/service, audio focus, notifications, SAF, and platform playback integration.
- Rust: provider-independent domain logic and CPU/data-heavy components where native code provides a measurable benefit.
- Provider adapters: isolated behind capability-aware interfaces; no provider is selected until API terms and playback/download rights are reviewed.

## Planned module contracts
- `catalog_engine`: normalized artist/album/track metadata and pagination.
- `provider_engine`: provider capabilities, auth state, catalog/playback entitlement declarations.
- `streaming_engine`: authorized stream descriptors, retry/backoff, cancellation, network policy.
- `audio_engine`: Rust-side audio processing only if justified; Android Media3 remains the initial output/playback owner.
- `offline_engine`: entitlement-gated download jobs and integrity metadata.
- `storage_engine`: migrations and durable metadata/cache index.
- `music_core`: orchestration and stable FFI surface.

These modules are planned, not implemented in Phase 1.
