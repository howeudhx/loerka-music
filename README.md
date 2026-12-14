# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.6-arm64-v8a.apk`

- version 1.6.6 (versionCode 103), arm64-v8a, minSdk 26, targetSdk 36
- md5 `5653ea5757ec91b687f0967cf995bfc0`
- size 48,225,151 bytes
- upgrading quality no longer waits half a minute: the silent proof of a new stream is capped at 8 seconds and the earlier pending lookup at 2, so a copy that cannot be proven quickly is dropped and the track plays on unchanged
- scrolling while a song plays redraws the page far less: the playing-bars animation stepped from 40 to 20 frames a second
- keeps 1.6.5: no preparation screen after an update, lossless badge stops shimmering, upgrade search capped at 6 seconds

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
