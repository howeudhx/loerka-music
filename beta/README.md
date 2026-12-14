# beta

Test builds. These may be unstable; install them if you want fixes before they reach `public/`.

## Builds

| File | Version | Notes |
| --- | --- | --- |
| `BitChord-1.6.8-arm64-v8a.apk` | 1.6.8 (105) | upgrading badge can no longer stick, warm phone keeps 120 Hz |
| `BitChord-1.6.7-arm64-v8a.apk` | 1.6.7 (104) | upgrade proof fixed, scroll drops detail while the list moves |
| `BitChord-1.6.6-arm64-v8a.apk` | 1.6.6 (103) | shorter upgrade waits, no swap when nothing better is proven |
| `BitChord-1.6.5-arm64-v8a.apk` | 1.6.5 (102) | setup overlay removed, no always-on animations |
| `BitChord-1.6.4-arm64-v8a.apk` | 1.6.4 (101) | no thermal slowdown: a warm phone keeps full frame rate |

`BitChord-1.6.8-arm64-v8a.apk` — latest

- arm64-v8a, minSdk 26, targetSdk 36
- md5 `f3c7f43913348bb13102af45709e45a4`
- size 48,225,155 bytes
- "Upgrading quality" no longer sticks: the badge set had no expiry, so one lookup that never reported kept it up for the whole session. Each start now carries a 20 s budget (`LOSSLESS_RACE_BUDGET_MS`) and a 500 ms sweep clears a set whose deadline has passed; music never waits on the lookup either way
- no 60 Hz drop on a warm phone: the window used to ask for nothing, and the platform's power policy answers that by halving the rate. The ordinary state now asks for the panel's fastest mode and refuses the power trade (`PowerPosture.refreshRequestFor`); battery saver and Low Performance still lower it
- heat stops background analysis, not frames: `PowerManager.addThermalStatusListener` keeps the status live and no analysis pass starts at MODERATE or above (`ThermalBudget`), so the ONNX work does not compete with the UI while the phone is hot
