# Build and verification

## Required toolchain
- JDK 17
- Android SDK platform 35 and build tools
- Android NDK 27.2.12479018
- Rust stable with `aarch64-linux-android`
- `cargo-ndk`
- Gradle 8.9

## Native
```sh
cargo test --manifest-path rust/music_core/Cargo.toml
cargo ndk -t arm64-v8a -o app/src/main/jniLibs build --manifest-path rust/music_core/Cargo.toml --release
```

## Android
```sh
gradle --no-daemon assembleDebug
```

## CI
GitHub Actions runs on every branch push, pull requests targeting `main`, and manual dispatch. It builds the Rust ARM64 shared library, runs Rust unit tests, assembles the Android debug APK, verifies that the APK contains `lib/arm64-v8a/libtunebear_core.so`, and uploads `tunebear-debug-arm64` for 14 days.

A successful workflow proves CI compilation and package structure only. It does not prove playback behavior or compatibility on a physical device.
