# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.7-arm64-v8a.apk` | 1.6.7 (104) | upgrade proof fixed, scroll drops detail while the list moves |
| `BitChord-1.6.6-arm64-v8a.apk` | 1.6.6 (103) | shorter upgrade waits, no swap when nothing better is proven |
| `BitChord-1.6.5-arm64-v8a.apk` | 1.6.5 (102) | setup overlay removed, no always-on animations |
| `BitChord-1.6.4-arm64-v8a.apk` | 1.6.4 (101) | no thermal slowdown: a warm phone keeps full frame rate |

`BitChord-1.6.7-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- md5 `7e0fac1c518b5f3c284ec1ed9d870b5c`
- size 48,225,147 bytes
- the audition used to chase a target that moved with playback; on a connection near the bitrate it never converged, so an upgrade waited out its whole window and found nothing. The mark is fixed now, so the proof finishes in the time the download actually takes
- `LocalFeedMoving` is fed by every page's scroll for the first time, so a moving list draws the cheap scrim instead of the live blur and holds the playing bars still
