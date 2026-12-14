# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.10-arm64-v8a.apk`

- version 1.6.10 (versionCode 107), arm64-v8a, minSdk 26, targetSdk 36
- size 48,241,531 bytes, md5 `e0595ee78b0c762d61e9632f949f4dd9`
- lyrics move like the player does: the line being sung lands first and the lines behind it follow, each coming in dimmed and softly blurred while it is still behind and sharp as it lands — the same coordinated fade and motion blur as the play/pause glyph
- a track's lyrics arrive in that order, the whole panel in 500 ms, instead of all at once; reading by hand fades rows in and out at the edge of the frame instead of clipping them
- efficiency mode switches itself on at 49 °C, at the platform's SEVERE status, or at 15% battery, without waiting for a tap; เพิกเฉย releases it for this episode and ไม่แจ้งเตือนอีกในวันนี้ for the rest of the day, and it releases itself at 44 °C
- the player's background is a still flat colour: no drifting mesh, no full-screen blur
- the lower deck and controls slide on one spring at the player's own pace (507 ms) instead of a 420 ms tween, so an interrupted slide continues from where it is
- keeps 1.6.9: the red thermal notice, the 85/60 Hz lock and the effect cut; and 1.6.8's "Upgrading quality" fix

`beta/BitChord-1.6.9-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
