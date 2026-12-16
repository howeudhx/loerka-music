# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.21-arm64-v8a.apk`

- version 1.6.21 (versionCode 118), arm64-v8a, minSdk 26, targetSdk 36
- **defaults:** unfocused-lyrics blur and hide status bar in the player are
  both on out of the box
- **nerd stats moved:** they now sit directly above the play/pause row in the
  player (portrait, landscape and fullscreen), like Apple Music's quality line,
  instead of over the sleeve
- **quality badge:** shown as an icon only — Lossless, Hi-Res Lossless, Dolby
  Atmos and High Quality each have their own glyph, with the label kept for
  accessibility
- **Thai font:** Google Sans Regular/Medium/SemiBold/Bold (same weight steps
  as SF Pro), set as the default Thai face in the player/lyrics and the HTML
  environment page
- **scroll motion blur removed** from every browse page at 100%

`beta/BitChord-1.6.20-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
