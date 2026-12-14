# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.8-arm64-v8a.apk`

- version 1.6.8 (versionCode 105), arm64-v8a, minSdk 26, targetSdk 36
- md5 `f3c7f43913348bb13102af45709e45a4`
- size 48,225,155 bytes
- the "Upgrading quality" badge can no longer stick: a lookup that never reported used to hold it up for the whole session. Every start now carries a 20 s budget that a 500 ms sweep enforces, and playback never waits on it
- a warm phone keeps its fast panel: the window used to ask the display for nothing, which the platform answers by dropping to 60 Hz. The ordinary state now asks for the panel's fastest mode and opts out of the power trade; battery saver and Low Performance still lower it
- heat pauses the background analyzer instead of the frames: the thermal status is live through `PowerManager.addThermalStatusListener` and nothing starts at MODERATE or above
- keeps 1.6.7: fixed upgrade proof mark and scroll that drops detail while a list moves

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
