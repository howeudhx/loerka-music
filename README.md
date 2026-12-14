# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.11-arm64-v8a.apk`

- version 1.6.11 (versionCode 108), arm64-v8a, minSdk 26, targetSdk 36
- size 48,241,539 bytes, md5 `0be602d862e3d1b79f2f59e36b873ca5`
- **lyrics no longer pop in.** A row the list has only just composed used to
  start at its finished opacity, so it appeared in a single frame. Every row now
  enters from nothing over 280 ms with 5 dp of blur, and the panel's own arrival
  starts from nothing too instead of being drawn once at full strength
- rows fade at the edge of the frame on every scroll, in both directions, not
  only while dragging; the edge maths is one index step per row instead of a
  scan of the visible rows, and each row's blur effect is rebuilt only when its
  whole-pixel radius changes
- 1.6.10: in-order lyrics arrival with fade + motion blur, automatic efficiency
  mode at 49 °C / SEVERE / 15% battery, still player backdrop, one spring at
  507 ms for the deck and controls

`beta/BitChord-1.6.10-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
