# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.14-arm64-v8a.apk` | 1.6.14 (111) | environment page replaced with the supplied Winter Hollow UI, fonts bundled |
| `BitChord-1.6.13-arm64-v8a.apk` | 1.6.13 (110) | heat notice as a dark dashboard, instant player backdrop, white terms sheet |
| `BitChord-1.6.12-arm64-v8a.apk` | 1.6.12 (109) | lyrics rows bounce into place, backdrop crossfade shortened |
| `BitChord-1.6.11-arm64-v8a.apk` | 1.6.11 (108) | lyrics rows no longer pop in at full opacity |
| `BitChord-1.6.10-arm64-v8a.apk` | 1.6.10 (107) | lyrics handover: move, fade and blur from one lag value |
| `BitChord-1.6.9-arm64-v8a.apk` | 1.6.9 (106) | heat and low-battery notices, fixed-rate panel, flat player, UI test page |

`BitChord-1.6.14-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- size 48,634,660 bytes
- **environment page**: `assets/ui/environment.html` is now the supplied Winter Hollow page, unchanged apart from its overlay kicker and scene index being hidden, and its fonts (Manrope, Noto Sans Thai, DM Mono) shipped in `assets/ui/fonts/` so Thai renders offline instead of falling back to tofu
- **Kawnew ui**: the page still opens from the UI test page; the Update API payload is handed to the page only if the page defines the hook, so a page without it no longer throws

### UI test page

On the certificate page, type `Kawnew ui` and press the button: it opens both heat notices without waiting for a hot phone or a flat battery, plus the environment page. The code is a string, never sent to the certificate API, so it cannot unlock or replace a real certificate.
