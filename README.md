# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.19-arm64-v8a.apk`

- version 1.6.19 (versionCode 116), arm64-v8a, minSdk 26, targetSdk 36
- size 48,635,656 bytes, md5 `73fa61e16aa543ef14320befc865bd8f`
- **scroll motion blur, optimized and everywhere it belongs.** Lists lean
  while you throw them — the blur is quantised to six steps with one cached
  render effect per step, so a fling reuses a handful of effects instead of
  building one per frame. Lists that cannot scroll do nothing, and a frame
  where the speed has not crossed a step writes nothing
- **it covers every browse page** — home, library, mixes, explore, search,
  detail, history, replay, Spotify library, playlist reorder, the playlist
  picker and the download manager. The player's lyrics and queue and the
  settings pickers stay sharp, as they should
- **it steps aside when the phone is saving itself.** The blur runs only at
  full detail: the moment heat or low battery lowers the level, it is off

`beta/BitChord-1.6.16-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
