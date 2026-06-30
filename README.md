# spectre-overlay

Stripped, hardcoded fork of [Iconify](https://github.com/Mahmud0808/Iconify) modules.

## Why

Iconify's full app reads every toggle live from XSharedPreferences (`Xprefs`) on every
hook invocation, including on config-change-triggered relayouts (rotation, etc). On
crDroid + blazer this produced a real bug: a landscape-only fabricated resource overlay
(`tablet_qs_landscape`, driven by the `TABLET_HEADER`/`TABLET_LANDSCAPE` toggles) zeroed
`qs_header_system_icons_area_height` for landscape, and a brief sensor-triggered rotation
flip (0→90→0, lock notwithstanding) left that override partially applied after snapping
back to portrait — clipping the status bar icon row until a SystemUI restart.

The fix isn't patching that one overlay — it's removing the entire class of bug by
killing the live-preference-reading layer. A hook that reads a hardcoded `val` at
`handleLoadPackage()` time can't go stale on a relayout, because there's nothing to
re-read.

## Scope (from live device prefs, captured 2026-06-30)

Source of truth pulled from `/data/user_de/0/com.drdisagree.iconify/shared_prefs/com.drdisagree.iconify.preferences.xml` on `blazer`.

- **Status bar**: tint mode 1, custom color `#00FFB3`, clock position 0, not clickable, no chip
- **Notifications**: style 12, transparency on, color/footer-button fixes on, no ongoing chip
- **Lockscreen clock**: style 56, custom color **tied to status bar accent** (`#00FFB3`), hide carrier, hide lock icon
- **Quick settings**: transparency on, hide carrier. **No tablet header / tablet landscape** (this was the bug source, dropped intentionally)
- **Battery**: custom style 31, battery icon hidden, custom fill/charging/power-save colors, width 10 / height 12
- **Nav bar**: hide pill, full-screen display mode, GCAM lag fix, left-gesture disabled, keyboard buttons shown
- **Media player**: compact, blurred artwork (radius 35), no progress wave
- **Volume panel**: percentage shown, no safety warning dialog
- **Icon styles**: WiFi style 14, cellular style 20
- **Global**: UI scale 0.8, text scale 1.3, corner radius 23
- **Explicitly dropped**: Monet accent/gradient (handled by Colorblendr instead), all `STATUSBAR_CLOCK_CHIP_*` params (chip disabled), tablet header/landscape, settings UI/Compose app shell entirely

## Architecture

- `Config.kt` — single object holding every hardcoded value above. This is the only
  file that should ever need editing to change behavior.
- Module files ported from Iconify's `xposed/modules/*`, with every `Xprefs.apply { ... }`
  read replaced by a direct reference into `Config`. `updatePrefs()` overrides and their
  preference-key dispatch `when` blocks are deleted entirely — there's nothing to update.
- No settings Activity, no Compose UI, no DataStore/SharedPreferences at runtime. Manifest
  declares only the Xposed module metadata.
- Pure resource/color overlays (no method hooks needed) get pulled out into a static RRO
  instead of staying as Xposed hooks, where practical.

## Status

- [x] Repo scaffold + scope doc
- [x] `Config.kt`
- [ ] Port `StatusbarMisc` (tint + clock position/clickability)
- [ ] Port `LockscreenClock` (style 56 + tied accent color)
- [ ] Port `Miscellaneous` (notification fixes, QS carrier hide — *without* tablet header/landscape)
- [ ] Port battery, nav bar, media player, volume, icon-style modules
- [ ] Strip `ModPack`/toolkit base classes down to what's actually called
- [ ] Trim `AndroidManifest.xml` + `build.gradle.kts` (drop Compose, DataStore, settings app deps)
- [ ] Build + flash, verify against the rotation-flip repro
