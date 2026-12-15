# Build and verification

## Required toolchain
- JDK 17
- Android SDK platform 35 and build tools
- Android NDK 27.2.12479018
- Rust stable with `aarch64-linux-android`
- `cargo-ndk`

## Native
`cargo ndk -t arm64-v8a -o app/src/main/jniLibs build --manifest-path rust/music_core/Cargo.toml --release`

## Android
`gradle --no-daemon assembleDebug`

## Artifact checks
The CI workflow checks that the debug APK exists, is a valid ZIP archive, and contains the required native ABI library path `lib/arm64-v8a/libmusic_core.so`. It also prints APK size and SHA-256.
