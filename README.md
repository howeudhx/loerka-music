# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.7-arm64-v8a.apk`

- version 1.6.7 (versionCode 104), arm64-v8a, minSdk 26, targetSdk 36
- md5 `7e0fac1c518b5f3c284ec1ed9d870b5c`
- size 48,225,147 bytes
- quality upgrade fixed at the cause: the proof step aimed twelve seconds past the *live* position, so the mark moved away as the track played and a hi-res copy was never proven — it now aims at a fixed point, and an upgrade that cannot be proven still swaps nothing
- scrolling finally drops detail: the app had a "feed is moving" signal that nothing fed, so every list scrolled at full detail. It is now fed by every page's scroll, and while it moves the top-edge blur falls back to a scrim and the playing bars hold still, both restored 140 ms after the list settles
- keeps 1.6.6: bounded upgrade search and proof, no preparation screen, no always-on shimmer

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
