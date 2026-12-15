# TuneBear Development Schedule

Planning baseline: 10 weeks. Each phase is gated by a reproducible CI build and a test report. Dates are relative until a start date and contributor capacity are agreed.

| Week | Phase | Work | Exit criteria |
|---|---|---|---|
| 1 | Build foundation | Stabilize Android SDK/NDK, Rust ARM64 build, Gradle build, artifact verification | CI green; APK contains intended ARM64 native library |
| 2 | Local playback | Media3 player, MediaSession controller, file/URI source, audio focus, lifecycle | Play/pause/seek and background playback tested with local files |
| 3 | Local library | MediaStore scan, Room schema, track/album/artist/playlist repository | Library survives restart; permissions and empty-library states tested |
| 4 | Player UX | Queue, Now Playing, notification, lock screen, tablet layout | UI controls stay synchronized with MediaSession |
| 5 | Provider framework | Provider contract, capability model, OAuth PKCE, encrypted token vault, mock provider | Mock provider passes contract tests; no secrets in source control |
| 6 | Provider 1 | Official SDK/API integration, authorization, search, metadata, permitted playback | Real account flow tested; unsupported operations reported honestly |
| 7 | Provider 2 | Second adapter, metadata normalization, availability mapping | Two providers pass the same adapter contract tests |
| 8 | Unified experience | Mixed-source library, provider-aware queue, deep links and source handoff | Local and remote tracks are clearly distinguished |
| 9 | Hardening | Token expiry, rate limits, offline/network loss, background behavior, security review | Regression suite passes; known limitations documented |
| 10 | Release candidate | Release build, checksums, install guide, contributor test plan | Testable candidate and reproducible build evidence |

## Non-negotiable gates

- Never extract, proxy, cache, or redistribute provider audio unless explicitly permitted by that provider.
- A catalog/search API does not imply playback rights.
- Every provider advertises capabilities; the UI must hide or disable unsupported actions.
- Provider tokens are encrypted with Android Keystore and never committed to Git.
- A provider is not marked supported until authorization and an end-to-end permitted use case are tested on a real account.
- Physical-device compatibility is reported separately from CI build success.
