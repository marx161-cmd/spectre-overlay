package com.drdisagree.spectreoverlay

/**
 * The full module list. One entry point, one toggle in LSPosed Manager.
 *
 * INFRA (kept close to Iconify's original — not preference-driven, just
 * shared hooking/view utilities other modules need):
 *   - MyConstraintSet       (layout constraint helper used by LockscreenClock)
 *   - GraphicsColorKt       (color blending utils used by battery/clock)
 *   - ThemeChangeCallback   (lockscreen clock recolors on theme change)
 *   - ControllersProvider, HeadsUpCallback, QsShowingCallback,
 *     KeyguardShowingCallback, DozeCallback, ConfigurationCallback
 *                           (lifecycle plumbing for AOD/lockscreen clock)
 *   - SettingsLibUtils, HookCheck (top-priority bootstrap, required first)
 *
 *   Explicitly NOT pulled in: ActivityLauncherUtils, LaunchableViews,
 *   ExpandableViews — these exist to make elements clickable/launchable.
 *   Nothing in our config is clickable (STATUSBAR_CLOCK_CLICKABLE=false,
 *   lockscreen clock isn't either), so this whole click-handling chain
 *   is dead weight and dropped.
 *
 * FEATURE MODULES (ported, Xprefs -> Config):
 *   - StatusbarMisc         tint link, clock position, clickability=false
 *   - BatteryStyleManager   custom battery style/colors/dimensions
 *   - LockscreenClock       style 56, accent tied to status bar color
 *   - Miscellaneous         QS carrier hide -- WITHOUT tablet header/landscape
 *   - QSTransparency        quick settings panel transparency
 *   - ColorizeNotificationView   notification style/color/footer-button fixes
 *   - VolumePanel           percentage shown, no safety warning
 *   (navbar + media player modules: still need to locate exact source files,
 *   not yet confirmed which class owns NAVBAR_*/COMPACT_MEDIA_PLAYER -- TODO)
 *
 * EXPLICITLY DROPPED (either disabled in source config, or superseded):
 *   - ClockChip              (STATUSBAR_CLOCK_CHIP = false)
 *   - DualStatusbar          (DUAL_STATUSBAR = false)
 *   - OnGoingActionChip      (ONGOING_ACTION_CHIP = false)
 *   - StatusbarLogo, AppIconsInStatusbar, SwapSignalNetworkType,
 *     SwapWiFiCellular       (not in keep list)
 *   - QuickSettings.kt module -- this is where TABLET_HEADER/TABLET_LANDSCAPE
 *     lived and generated the tablet_qs_landscape overlay that broke the
 *     status bar. Excluding the whole file until confirmed safe to
 *     cherry-pick the non-tablet parts of it.
 *   - HeaderClock, HeaderImage, QSGrid, QSTheme, HeadsUpBlur,
 *     AppIconInNotification, PerAppVolume   (not requested)
 *   - AlbumArt, DepthWallpaper, LockscreenWeather, LockscreenVisualizer,
 *     LockscreenWidgets      (not requested)
 *   - Monet accent/gradient  (Colorblendr handles this instead)
 */
object SpectreEntryList {
    // Populated as each module is ported -- see README checklist.
}
