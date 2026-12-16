# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.23-arm64-v8a.apk` | 1.6.23 (120) | explicit web routes, Discord settings in browser, accessibility icons, 1.6.22 features |
| `BitChord-1.6.22-arm64-v8a.apk` | 1.6.22 (119) | motion blur settings, Liquid Glass tuning, four-line lyrics, large-screen layout fills, transport under album art |
| `BitChord-1.6.21-arm64-v8a.apk` | 1.6.21 (118) | unfocused-lyrics blur and hide status bar defaults, nerd stats above transport, icon-only quality badge, Google Sans Thai font |
| `BitChord-1.6.16-arm64-v8a.apk` | 1.6.16 (113) | scene matches the HTML's fullscreen metrics, sharper render floor, black player backdrop with no cover |
| `BitChord-1.6.15-arm64-v8a.apk` | 1.6.15 (112) | environment page: scene only, its words from the Update API |
| `BitChord-1.6.14-arm64-v8a.apk` | 1.6.14 (111) | environment page replaced with the supplied Winter Hollow UI, fonts bundled |

`BitChord-1.6.23-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- size 48,971,264 bytes
- **web shell**: explicit route table for every page (`/home`, `/new`, `/search`, `/settings`, `/settings/discord`, `/settings/listen-together`, `/spotify`, `/debug`, `/extension`, albums, artists, playlists, browse, library, invite) so navigation never hits a 404
- **Discord settings**: row always visible under Account & Integrations, Presence section renders a clear state without the extension, Listen Together link included
- **accessibility**: decorative SVG icons marked `aria-hidden`, Extension link underlined
- kept from 1.6.22: motion blur switch and strength slider, Liquid Glass profiles, four-line lyrics window, large-screen layout, transport under album art, 1600 dp landscape cap

### UI test page

On the certificate page, type `Kawnew ui` and press the button: it opens both heat notices without waiting for a hot phone or a flat battery, plus the environment page. The code is a string, never sent to the certificate API, so it cannot unlock or replace a real certificate.
