# TuneBear Development Schedule

Planning baseline: 10 weeks. Dates are relative until a start date and contributor capacity are agreed. The initial external-provider scope is Spotify and YouTube Music only.

| Week | Phase | Work | Exit criteria |
|---|---|---|---|
| 1 | Build foundation | Stabilize Android SDK/NDK, Rust ARM64 build, Gradle build, artifact verification | CI green; APK contains intended ARM64 native library |
| 2 | Local playback | Media3 player, MediaSession controller, file/URI source, audio focus, lifecycle | Play/pause/seek and background playback tested with local files |
| 3 | Local library | MediaStore scan, Room schema, track/album/artist/playlist repository | Library survives restart; permissions and empty-library states tested |
| 4 | Player UX | Queue, Now Playing, notification, lock screen, tablet layout | UI controls stay synchronized with MediaSession |
| 5 | Provider framework | Provider contract, capability model, OAuth PKCE, encrypted token vault, provider settings UI | Mock provider passes contract tests; no secrets in source control |
| 6 | Spotify | Register app, integrate official Android App Remote SDK, authorize remote control, player state and commands | Real Spotify account can connect and control playback in Spotify app |
| 7 | YouTube Music | Implement URL intake, official-app/web handoff, external-source metadata model | TuneBear reliably opens official YouTube Music destination; no unsupported audio extraction |
| 8 | Unified experience | Provider-aware library, source labels, search entry points, queue rules and handoff | Local tracks play locally; Spotify and YouTube Music actions are accurately represented |
| 9 | Hardening | Token expiry, app missing/offline states, rate limits, lifecycle, security review | Regression suite passes; provider limitations documented |
| 10 | Release candidate | Release build, checksums, install guide, contributor test plan | Testable candidate and reproducible build evidence |

## Non-negotiable gates

- Spotify integration uses the official SDK and user-authorized remote control; it is not an in-app Spotify audio decoder.
- YouTube Music starts as an official app/web handoff, not a custom audio player or extractor.
- Never extract, proxy, cache, or redistribute provider audio unless explicitly permitted by that provider.
- A catalog/search API does not imply playback rights.
- Every provider advertises capabilities; unsupported actions must be hidden or disabled.
- Provider tokens are encrypted with Android Keystore and never committed to Git.
- A provider is not marked supported until its permitted end-to-end use case is tested on a real account.
- Physical-device compatibility is reported separately from CI build success.
