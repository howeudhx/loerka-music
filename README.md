# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.5-arm64-v8a.apk`

- version 1.6.5 (versionCode 102), arm64-v8a, minSdk 26, targetSdk 36
- md5 `afeb0223460b56dd95237d5f4d3483d4`
- size 48,225,155 bytes
- the setup screen that showed on every update or install is gone: preparation runs silently in the background
- nothing in the app animates without pause any more, so the page stops redrawing (and re-blurring its glass) between touches
- upgrading a track's audio quality answers within six seconds instead of waiting on the slowest source
- keeps the 1.6.4 change: a warm phone keeps full frame rate, battery saver still lowers the canvas rate

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
