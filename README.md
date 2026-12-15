# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.20-arm64-v8a.apk`

- version 1.6.20 (versionCode 117), arm64-v8a, minSdk 26, targetSdk 36
- **the scroll blur no longer stutters.** The old reading counted every row
  that went past as a fixed hop, so the speed estimate jumped at each row
  boundary and the radius flickered; it now reads true pixel movement and
  averages it over the last few frames, and every blur effect is built once at
  composition instead of mid-scroll
- **it engages later and glides:** sharp through an ordinary scroll, the
  softening begins past a brisk pace and reaches full at a hard fling, following
  the hand down smoothly as the fling decays
- still on every browse page — home, library, mixes, explore, search, detail,
  history, replay, Spotify library, playlist reorder, the playlist picker and
  the download manager — and still off in the player, the settings pickers, and
  whenever heat or low battery lowers the detail level

`beta/BitChord-1.6.16-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
