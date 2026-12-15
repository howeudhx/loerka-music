# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.16-arm64-v8a.apk` | 1.6.16 (113) | scene matches the HTML's fullscreen metrics, sharper render floor, black player backdrop with no cover |
| `BitChord-1.6.15-arm64-v8a.apk` | 1.6.15 (112) | environment page: scene only, its words from the Update API |
| `BitChord-1.6.14-arm64-v8a.apk` | 1.6.14 (111) | environment page replaced with the supplied Winter Hollow UI, fonts bundled |
| `BitChord-1.6.13-arm64-v8a.apk` | 1.6.13 (110) | heat notice as a dark dashboard, instant player backdrop, white terms sheet |
| `BitChord-1.6.12-arm64-v8a.apk` | 1.6.12 (109) | lyrics rows bounce into place, backdrop crossfade shortened |

`BitChord-1.6.16-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- size 48,635,648 bytes
- **environment page**: the scene keeps the HTML's own fullscreen metrics (headline `clamp(34px,4vw,58px)`, copy 28px off the bottom), so the composition matches the supplied page; the dashboard chrome stays hidden
- **render**: balanced profile, 1.5 pixel ratio, 1024 shadow map, and the adaptive ratio can no longer fall below 0.85, so the scene stays sharp when frames get slow
- **player backdrop**: with no sleeve loaded there is no hue to borrow, so the backdrop is black instead of the stock gradient's blue; a cover's own palette still takes over as soon as it arrives

### UI test page

On the certificate page, type `Kawnew ui` and press the button: it opens both heat notices without waiting for a hot phone or a flat battery, plus the environment page. The code is a string, never sent to the certificate API, so it cannot unlock or replace a real certificate.
