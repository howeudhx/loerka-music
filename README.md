# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.30-arm64-v8a.apk`

- version 1.6.30 (versionCode 127), arm64-v8a, minSdk 26, targetSdk 36
- built from the current source with tighter Thai lyric spacing, lyric spacing
  sliders also under Playback, and a plain solid Search UI (Liquid Glass
  removed from Search, kept on the bar); versionCode 127 installs over 1.6.29 (versionCode 126)
- **Thermal Guard notice:** Material 3 dark `#101216` dashboard sheet, 20 dp
  corners, one red action (`#FF5A4E`), ranked trade-off rows naming each
  effect, live reading / loading / mode-on status line, and the restore note
- **Search Liquid Glass separate:** Settings › BETA switch (off by default)
  keeps the Search page flat while the navigation bar keeps its glass
- **thicker music bar:** icon-only bottom bar with 27 dp icons and more
  vertical padding
- **lyric spacing adjustable:** Thai tight / English original defaults with a
  0–100% spacing slider under Lyrics, applied in both lyrics views
- **motion blur on by default:** strength follows the display refresh rate —
  60 Hz 30%, 80–90 Hz 20%, 120 Hz and up 10% — and updates when the rate changes
- **search crash fixed:** suggestion and typeahead results are de-duplicated
  before reaching the list and the suggestion panel is one keyed item instead
  of duplicate-keyed rows; pressing Search from the bar no longer crashes
- **Liquid Glass restored to 1.6.20 behaviour:** on/off plus the Performance
  switch; tuning profiles removed
- **lyrics:** defaults to 7 lines, slider 2–30 (30 = all lines), applied on
  large screens only; phones show all lines
- **large-screen landscape player:** keeps the track title, scrubber and
  volume bar
- **Thai fonts held app-wide:** the primary font falls back to the bundled Thai
  face on Android 10+ so Thai text no longer drops to the system font
- **web shell:** explicit route table for every page, Discord settings reachable
  from any browser, accessibility labels on decorative icons

`beta/BitChord-1.6.28-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
