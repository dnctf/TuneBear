# TuneBear Daily Execution Plan

Start date: 15 December 2026  
Target: Spotify + YouTube Music, Android ARM64, with local playback retained as a separate capability.

This is a working schedule, not a promise that provider access, account approval, or device testing will be available on a particular date. Each day closes only when its exit criteria are evidenced in GitHub or a test report.

| Date | Day | Scope | Deliverable | Exit criteria |
|---|---:|---|---|---|
| 15 Dec 2026 | 1 | Baseline audit and architecture correction | CI baseline report; capability-based provider contracts; this schedule | Existing build state recorded; provider contracts no longer force unsupported playback operations |
| 16 Dec 2026 | 2 | YouTube Music URL intake and validation | Strict HTTPS/host validator; unit tests | Rejects non-HTTPS, deceptive hosts, user-info URLs, and unsupported schemes |
| 17 Dec 2026 | 3 | YouTube Music app/web handoff | Android adapter with official-app attempt and browser fallback | Valid URLs open an official destination; invalid URLs never launch |
| 18 Dec 2026 | 4 | Spotify SDK integration feasibility | SDK provenance, distribution, terms and configuration decision | Official SDK source and current developer requirements verified; no guessed dependency or binary |
| 19 Dec 2026 | 5 | Spotify connection foundation | App Remote adapter or a documented integration gate | No fake connected state; missing client ID/SDK is reported explicitly |
| 20 Dec 2026 | 6 | Provider connection lifecycle | Connection state and error mapping | Connect, disconnect, app-missing and reconnect states have defined behavior |
| 21 Dec 2026 | 7 | Provider settings UI | Spotify and YouTube Music source cards | UI displays only capabilities actually implemented |
| 22 Dec 2026 | 8 | Local library and source identity | Provider-aware track/source models and repository integration | External references cannot be mistaken for locally playable files |
| 23 Dec 2026 | 9 | Verification and hardening | Unit tests, CI review, security review | Tests and CI pass; unsupported actions are blocked |
| 24 Dec 2026 | 10 | Candidate packaging and tester notes | ARM64 debug artifact if CI succeeds; install/test guide | Artifact is downloadable and checksum recorded; device/account test gaps are explicit |

## Work rules

- Spotify playback remains owned by the official Spotify app through the official App Remote SDK.
- YouTube Music starts as official app/web handoff only. TuneBear must not claim external playback state or controls without a supported interface.
- Do not use unofficial APIs, scraping, stream extraction, audio separation, hidden background playback, offline copying, or Premium bypass.
- Do not add an SDK dependency until its official distribution method and applicable terms are verified.
- Never commit client secrets, access tokens, refresh tokens, or signing credentials.
- CI success proves a build, not real-account behavior or physical-device compatibility.
- The target Huawei MatePad Air 2023 / HarmonyOS 4.2 requires separate installation and runtime testing.

## Day 1 completion record

- Inspected main branch, provider models/contracts, registry, Android manifest, Gradle configuration, and ARM64 workflow.
- Found that the original provider contract forced all providers to implement playback controls, which misrepresented a YouTube Music handoff adapter.
- Split provider identity from optional catalog search, remote playback, and external-link capabilities.
- CI run for the starting HEAD was still building at the time of the audit; final outcome must be recorded after completion.
