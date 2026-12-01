# Simple Edge — Wear OS 5+ Watch Face (Galaxy Watch 7)

A minimalist pure-black analog watch face built with **Watch Face Format (WFF) v2** (`minSdk = 34`, `targetSdk = 36`) for **Galaxy Watch 7** and Wear OS 5 / 6.

## Design
- **Active Mode**: Pure `#000000` OLED dial, floating white capsule hour & minute hands with a crisp gap around the hollow white center ring, smooth-sweeping coral-red second hand with counterweight tail, and very small edge markers tucked tight against the bezel.
- **Always-On Display (AOD)**: Outlined hollow hour & minute hands + matching hairline hollow center ring + dimmed edge markers (no second hand). Measured AOD On-Pixel Ratio is **~1.12%** (well under the 15% Wear OS limit).
- **On-Watch Customization** (long-press watch face → Customize → **Edge Markers**):
  1. **Fine Lines (Hours & Min)** *(default)* — subtle outer-rim hour & minute ticks
  2. **Hour Lines (12)** — 12 tiny radial hour ticks at the edge
  3. **Micro Dots (Hours & Min)** — tiny circular dot ring at the edge
  4. **Hour Dots (12)** — 12 minimal hour dots at the edge

## Preview in Browser
Open [`preview.html`](preview.html) in any browser to toggle **Active / AOD (Outlined)** and test all 4 edge marker styles.

## Build & Install on Galaxy Watch 7

### 1. Build Debug APK
```powershell
.\gradlew.bat assembleDebug
```
Output APK: `app\build\outputs\apk\debug\app-debug.apk`

### 2. Sideload via Wireless ADB
1. On your Galaxy Watch 7: **Settings → About watch → Software information** → tap **Software version** 7 times to enable Developer Options.
2. Go to **Settings → Developer options → ADB debugging** (ON) and **Wireless debugging** (ON).
3. Tap **Pair new device** and run on your PC (same Wi-Fi network):
```powershell
adb pair <WATCH_IP>:<PAIR_PORT>
adb connect <WATCH_IP>:<CONNECT_PORT>
adb install -r app\build\outputs\apk\debug\app-debug.apk
```
4. Long-press your watch face on the Galaxy Watch 7, swipe right to **Add watch face**, and pick **Simple Edge**.
