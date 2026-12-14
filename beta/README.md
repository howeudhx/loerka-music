# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.9-arm64-v8a.apk` | 1.6.9 (106) | heat and low-battery notices, fixed-rate panel, flat player, UI test page |
| `BitChord-1.6.8-arm64-v8a.apk` | 1.6.8 (105) | upgrading badge can no longer stick, warm phone keeps 120 Hz |
| `BitChord-1.6.7-arm64-v8a.apk` | 1.6.7 (104) | upgrade proof fixed, scroll drops detail while the list moves |
| `BitChord-1.6.6-arm64-v8a.apk` | 1.6.6 (103) | shorter upgrade waits, no swap when nothing better is proven |
| `BitChord-1.6.5-arm64-v8a.apk` | 1.6.5 (102) | setup overlay removed, no always-on animations |

`BitChord-1.6.9-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- size 48,241,535 bytes
- **heat notice**: at 49 °C battery temperature (or the platform's SEVERE thermal status) a Material 3 notice in the error colours asks whether to open performance mode. It has เปิด / เพิกเฉย / ไม่แจ้งเตือนอีกในวันนี้; the last one is stored as a date, so it asks again tomorrow
- **low-battery notice**: at 15% the same notice comes for the battery, and the panel is held at 60 Hz
- **while the mode is on**: a 120 Hz-or-faster panel is held at 85 Hz, anything else at 60 Hz; the glass bars and their blur stop processing while the full player is up and come back when it closes; the player backdrop is one flat colour with no drift and no blur (`ui/perf/ThermalPolicy.kt`, `ui/player/MeshGradient.kt`)
- **it lets go by itself**: once the battery is back to 44 °C or cooler and above 15%, the mode switches off. The mode is memory only, so a force-stop or a killed process always comes back at full detail
- **high performance settings**: turning it on no longer offers the battery-restriction dialog when the app is already unrestricted

### UI test page

On the certificate page, type `Kawnew ui` and press the button: it opens a page showing both notices, without waiting for a hot phone or a flat battery. The code is a string, never sent to the certificate API, so it cannot unlock or replace a real certificate.
