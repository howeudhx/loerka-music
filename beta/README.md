# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.24-arm64-v8a.apk` | 1.6.24 (121) | Thermal Guard heat notice with AA contrast, Liquid Glass restored to 1.6.20, speed-scaled vertical scroll smear, 7-line lyric default (2–30), large-screen landscape player, web shell routes |
| `BitChord-1.6.23-arm64-v8a.apk` | 1.6.23 (120) | explicit web routes, Discord settings in browser, accessibility icons, 1.6.22 features |
| `BitChord-1.6.22-arm64-v8a.apk` | 1.6.22 (119) | motion blur settings, Liquid Glass tuning, four-line lyrics, large-screen layout fills, transport under album art |
| `BitChord-1.6.21-arm64-v8a.apk` | 1.6.21 (118) | unfocused-lyrics blur and hide status bar defaults, nerd stats above transport, icon-only quality badge, Google Sans Thai font |
| `BitChord-1.6.16-arm64-v8a.apk` | 1.6.16 (113) | scene matches the HTML's fullscreen metrics, sharper render floor, black player backdrop with no cover |
| `BitChord-1.6.15-arm64-v8a.apk` | 1.6.15 (112) | environment page: scene only, its words from the Update API |
| `BitChord-1.6.14-arm64-v8a.apk` | 1.6.14 (111) | environment page replaced with the supplied Winter Hollow UI, fonts bundled |

`BitChord-1.6.24-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- size 48,972,168 bytes
- **heat notice (Thermal Guard)**: dark `#101216` sheet, 20 dp corners, one red action, ranked trade-off rows, live reading / loading / mode-on status, AA contrast on the restore note
- **Liquid Glass**: restored to 1.6.20 on/off plus Performance switch; tuning profiles removed
- **motion blur**: speed-scaled vertical smear on browse lists (max 3 dp, from 700 px/s), off in player and settings
- **lyrics**: default 7 lines, slider 2–30 (30 = all), large screens only
- **landscape player**: title, scrubber and volume bar kept on large screens
- **web shell**: explicit route table for every page, Discord settings in browser, accessibility labels

### UI test page

On the certificate page, type `Kawnew ui` and press the button: it opens both heat notices without waiting for a hot phone or a flat battery, plus the environment page. The code is a string, never sent to the certificate API, so it cannot unlock or replace a real certificate.
