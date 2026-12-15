# Loerka Music

APK downloads for Loerka Music (package `com.dev.bitchord`).

## Folders

| Folder | Who it is for | Contents |
| --- | --- | --- |
| [`beta/`](beta/) | testers | latest beta builds, fixed features first |
| [`public/`](public/) | everyone | stable builds only |

## Latest beta

`beta/BitChord-1.6.13-arm64-v8a.apk`

- version 1.6.13 (versionCode 110), arm64-v8a, minSdk 26, targetSdk 36
- size 48,443,787 bytes, md5 `47147047b6a01a925a7334949073f7ee`
- **the heat notice is a dark dashboard.** The heat sentence reads first, then
  the trade the mode makes as three ranked rows with the effect of each stated
  plainly — clip artwork stops, the player goes one colour, backdrop blur is
  off — then one red action: "ยอมรับและเปิดโหมดประหยัดความร้อน"
- **the notice states the phone.** A status line shows the reading
  (`42.3 °C · แบตเตอรี่ 38%`), `กำลังอ่านอุณหภูมิ…` before the first battery
  tick, and `โหมดประหยัดความร้อนเปิดอยู่` once the mode is on. It names the
  hold: 85Hz on a 120Hz panel, 60Hz when the panel is 60Hz or the battery is low
- เพิกเฉย and ไม่แจ้งเตือนอีกในวันนี้ sit under the action, with the way back
  written out: everything returns to normal when the app is closed. Past 45 °C
  both are dropped, as before
- the red action takes keyboard and remote focus, and the sheet's entrance is
  skipped when animations are switched off

`beta/BitChord-1.6.12-arm64-v8a.apk` is the previous build.

Download it, then allow install from unknown sources when the phone asks.

## Notes

- Only arm64-v8a is published here, the variant this app ships on.
- A build appears in `public/` only after it has been run on a device from `beta/`.
- The first minutes after installing an update are slower than normal on any
  Android app: the new code is compiled on the phone while it runs. The APK
  carries its baseline profile (`assets/dexopt/baseline.prof`) and
  `androidx.profileinstaller`, so this settles by itself, as it always has.
