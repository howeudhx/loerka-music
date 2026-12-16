# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.22-arm64-v8a.apk` | 1.6.22 (119) | motion blur settings, Liquid Glass tuning, four-line lyrics, large-screen layout fills, transport under album art |
| `BitChord-1.6.21-arm64-v8a.apk` | 1.6.21 (118) | unfocused-lyrics blur and hide status bar defaults, nerd stats above transport, icon-only quality badge, Google Sans Thai font |
| `BitChord-1.6.16-arm64-v8a.apk` | 1.6.16 (113) | scene matches the HTML's fullscreen metrics, sharper render floor, black player backdrop with no cover |
| `BitChord-1.6.15-arm64-v8a.apk` | 1.6.15 (112) | environment page: scene only, its words from the Update API |
| `BitChord-1.6.14-arm64-v8a.apk` | 1.6.14 (111) | environment page replaced with the supplied Winter Hollow UI, fonts bundled |

`BitChord-1.6.22-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- size 48,971,264 bytes
- **motion blur**: on/off switch and 10–100 % strength slider under Performance settings
- **Liquid Glass tuning**: Default / Performance / Quality / Custom profiles with sampling, refraction, depth and dispersion controls
- **lyrics**: four-line visible window (adjustable 2–8) with fade, active line larger than the rest
- **large screens**: player and tab bars widen to 720 dp (from 440 dp) on windows 840 dp and wider, Home shelf cards grow 1.5x, and the landscape player's transport sits under the album art; phones keep the old layout
- **landscape player**: capped at 1600 dp

### UI test page

On the certificate page, type `Kawnew ui` and press the button: it opens both heat notices without waiting for a hot phone or a flat battery, plus the environment page. The code is a string, never sent to the certificate API, so it cannot unlock or replace a real certificate.
