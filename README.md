# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.22-arm64-v8a.apk`

- version 1.6.22 (versionCode 119), arm64-v8a, minSdk 26, targetSdk 36
- **motion blur in settings:** on/off switch and a 10–100 % strength slider
  under Performance, saved and applied to the browse lists
- **Liquid Glass tuning:** Default / Performance / Quality / Custom profiles in
  Performance settings with sampling, refraction, depth and dispersion knobs
- **lyrics:** a four-line window (adjustable 2–8) with fades, the current line
  larger and the rest slightly smaller
- **large screens (16-inch class and up):** the floating player and tab bars
  widen from 440 dp to 720 dp, Home shelf cards grow half again as large, and
  in the landscape player the transport now sits directly under the album art
  (phone-sized windows are unchanged)
- **landscape player:** capped at 1600 dp

`beta/BitChord-1.6.21-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
