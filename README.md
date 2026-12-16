# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.28-arm64-v8a.apk`

- version 1.6.28 (versionCode 125), arm64-v8a, minSdk 26, targetSdk 36
- built from the current source with the Thai lyrics spacing, slimmer music
  bar, guarded Search navigation and refresh-rate motion blur fixes;
  versionCode 125 installs over 1.6.25 (versionCode 124)
- **Thai lyrics spacing:** line height and line spacing tightened for Thai in
  both the full Lyrics page and the album/player lyrics view
- **slimmer music bar:** bottom tab bar and glass navigation tabs are now
  icon-only (labels removed), and the bars and mini-player are reduced in height
- **Search navigation fixed:** pressing Search from the bar no longer crashes
  (focus requests wait for the field and are guarded)
- **motion blur on by default:** strength follows the display refresh rate —
  60 Hz 30%, 80–90 Hz 20%, 120 Hz and up 10% — and updates when the rate changes
- **search crash fixed:** suggestion and typeahead results are de-duplicated
  before reaching the list and the suggestion panel is one keyed item instead
  of duplicate-keyed rows, so typing in Search no longer bounces/crashes the app
- **Search page Liquid Glass:** suggestion panel, Top result and Clear button,
  filters and the clear control use the glass surface (with the solid fallback
  when glass is turned off)
- **Thai fonts held app-wide:** the primary font falls back to the bundled Thai
  face on Android 10+ so Thai text no longer drops to the system font
- **heat notice (Thermal Guard):** dark `#101216` dashboard sheet with 20 dp
  corners, one red action (`#FF5A4E`), ranked rows naming each trade-off,
  live reading / loading / mode-on status line, and the restore note raised to
  AA contrast
- **Liquid Glass restored to 1.6.20 behaviour:** on/off plus the Performance
  switch; tuning profiles removed
- **motion blur:** speed-scaled vertical smear on browse lists (max 3 dp,
  starts at 700 px/s), off in the player, settings and reduced motion
- **lyrics:** defaults to 7 lines, slider 2–30 (30 = all lines), applied on
  large screens only; phones show all lines
- **large-screen landscape player:** keeps the track title, scrubber and
  volume bar
- **web shell:** explicit route table for every page, Discord settings reachable
  from any browser, accessibility labels on decorative icons

`beta/BitChord-1.6.25-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
