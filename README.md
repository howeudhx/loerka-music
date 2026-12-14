# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.9-arm64-v8a.apk`

- version 1.6.9 (versionCode 106), arm64-v8a, minSdk 26, targetSdk 36
- size 48,241,535 bytes
- a hot phone now says so: at 49 °C a Material 3 notice in red asks whether to open performance mode, with เปิด, เพิกเฉย and ไม่แจ้งเตือนอีกในวันนี้ (remembered as a date, asked again tomorrow)
- the same notice comes at 15% battery; the panel is held at 60 Hz there
- saying yes holds the panel at 85 Hz on a 120 Hz-or-faster display (60 Hz otherwise), stops the glass bars and their blur from processing while the player is open, and plays the player on one flat colour with no blur or drift
- it turns itself off when the phone is back to 44 °C or cooler and the battery is above 15%; the mode lives in memory only, so a force-stop always returns the app to normal
- also: turning high performance on skips the battery-restriction dialog when the app is already unrestricted
- keeps 1.6.8: the "Upgrading quality" badge can no longer stick

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
