# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.6-arm64-v8a.apk` | 1.6.6 (103) | quality upgrade answers in seconds, no swap when nothing better is proven, lighter scroll |
| `BitChord-1.6.5-arm64-v8a.apk` | 1.6.5 (102) | setup overlay removed, no always-on animations, faster quality upgrade |
| `BitChord-1.6.4-arm64-v8a.apk` | 1.6.4 (101) | no thermal slowdown: a warm phone keeps full frame rate and keeps analyzing |
| `BitChord-1.6.3-arm64-v8a.apk` | 1.6.3 (100) | one-time setup screen with liquid glass; runs once per install or update |

`BitChord-1.6.6-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- md5 `5653ea5757ec91b687f0967cf995bfc0`
- size 48,225,151 bytes
- the proof of an upgraded stream is capped at 8 s and the earlier pending lookup at 2 s; the search itself at 6 s. If none of that finds a better copy in time, nothing is swapped and play continues
- playing bars step at 20 frames a second instead of 40, so a scrolling page under glass is redrawn half as often while music plays
