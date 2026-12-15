# Rust Music

Rust Music is an original Android music-player foundation with a Kotlin/Jetpack Compose UI and a Rust native core. Phase 1 is deliberately limited to proving the Android ↔ Rust boundary and producing an ARM64-only debug APK. It does **not** implement catalog search, streaming, DRM handling, or offline downloads.

## Platform
- Android 8.0 (API 26)+
- Target/compile SDK 35
- ARM64 only (`arm64-v8a`)
- JDK 17, Rust stable, Android NDK 27.2.12479018
- Kotlin + Jetpack Compose; Rust `cdylib` via JNI

## Build locally
1. Install JDK 17, Android SDK platform 35, and NDK 27.2.12479018.
2. Install Rust stable and `cargo-ndk` (`cargo install cargo-ndk`).
3. Add the Android target: `rustup target add aarch64-linux-android`.
4. Build native code:
   `cargo ndk -t arm64-v8a -o app/src/main/jniLibs build --manifest-path rust/music_core/Cargo.toml --release`
5. Build APK from this directory:
   `gradle --no-daemon assembleDebug`
6. APK output: `app/build/outputs/apk/debug/app-debug.apk`.

The GitHub Actions workflow performs the same native and Android build, checks the APK ZIP contents for `lib/arm64-v8a/libmusic_core.so`, and uploads `rust-music-debug-arm64` for 14 days.

## Architecture boundaries
- `music_core`: JNI entry point and minimal native health/version function.
- Android app: lifecycle, UI, and future Android Media3 integration.
- Planned Rust workspace modules (catalog, streaming, audio, providers, offline, storage) are intentionally **not** scaffolded as fake implementations. They will be introduced with concrete contracts and tests in later phases.

## Provider policy
No provider is selected. Any future adapter must use documented, authorized APIs and separately verify catalog, playback, and download rights. No DRM bypass or unauthorized extraction is in scope.

## License
Project source is currently provided as an independent bootstrap. Review dependency licenses and choose a project-wide license before public release.
