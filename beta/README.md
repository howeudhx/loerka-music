# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.15-arm64-v8a.apk` | 1.6.15 (112) | environment page: scene only, its words from the Update API |
| `BitChord-1.6.14-arm64-v8a.apk` | 1.6.14 (111) | environment page replaced with the supplied Winter Hollow UI, fonts bundled |
| `BitChord-1.6.13-arm64-v8a.apk` | 1.6.13 (110) | heat notice as a dark dashboard, instant player backdrop, white terms sheet |
| `BitChord-1.6.12-arm64-v8a.apk` | 1.6.12 (109) | lyrics rows bounce into place, backdrop crossfade shortened |
| `BitChord-1.6.11-arm64-v8a.apk` | 1.6.11 (108) | lyrics rows no longer pop in at full opacity |
| `BitChord-1.6.10-arm64-v8a.apk` | 1.6.10 (107) | lyrics handover: move, fade and blur from one lag value |

`BitChord-1.6.15-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- size 48,635,656 bytes
- **environment page**: the 3D winter scene fills the screen with its own overlay (kicker, LIVE RENDER, stage controls, scene index, headline and copy); the dashboard chrome around it (sidebar, hero, theme cards, telemetry, graphics profile, footer) is hidden
- **words from the API**: `https://raw.githubusercontent.com/howeudhx/Api/refs/heads/main/UpdateAPI.json` supplies the version, channel, title and notes; Kotlin reads the payload and hands it to the page, a browser path fetches it, and a copy of the last published payload is embedded as the last resort
- **render profile**: balanced — device pixel ratio 1.5, 1024 shadow map, bloom on

### UI test page

On the certificate page, type `Kawnew ui` and press the button: it opens both heat notices without waiting for a hot phone or a flat battery, plus the environment page. The code is a string, never sent to the certificate API, so it cannot unlock or replace a real certificate.
