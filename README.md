# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.12-arm64-v8a.apk`

- version 1.6.12 (versionCode 109), arm64-v8a, minSdk 26, targetSdk 36
- size 48,241,559 bytes, md5 `b2b9fdfec8c8ee1ed87be9777c96223d`
- **lyrics bounce up into place.** A row rises 14 dp into its position on a
  spring that overshoots slightly, fading in over the first part of the rise, so
  a line is read as arriving rather than appearing. The work is a layer update,
  not a recomposition, so it stays smooth with the list thrown quickly; the
  scroll-edge fade is gone
- **heat notice at 42 °C, and no choice past 45 °C.** From 42 °C the notice
  explains the trade; at 45 °C it uses the "ความร้อนสะสม" text, keeps only
  เปิด, and drops เพิกเฉย, "ไม่แจ้งเตือนอีกในวันนี้", back press and outside tap
- **player backdrop arrives at once.** The panel opens on the track's own
  dimmed palette colour instead of near-black, its first picture fades up over
  320 ms instead of snapping, and track-to-track crossfade is 560 ms
- **light mode is readable.** The glass tint is a cool off-white at 72 % rather
  than near-white at 40 %, so bars and their edges show on a bright background
- the terms gate is drawn as a white Material 3 sheet with an icon on the
  accept button; launcher label on the home screen is "เลอค่า", the in-app name
  stays English

`beta/BitChord-1.6.11-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
