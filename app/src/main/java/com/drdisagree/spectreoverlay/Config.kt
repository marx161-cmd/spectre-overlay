package com.drdisagree.spectreoverlay

import android.graphics.Color

/**
 * Single source of truth for every hardcoded value this module applies.
 * No XSharedPreferences, no DataStore, no live reads — nothing here is
 * re-evaluated after handleLoadPackage() runs, which is the whole point.
 *
 * To change behavior: edit a value here, rebuild, reflash. There is no
 * in-app settings screen by design.
 */
object Config {

    // ---- Shared accent -----------------------------------------------
    // Status bar tint and lockscreen clock accent are intentionally the
    // same color so they stay in sync without separate config.
    const val ACCENT_COLOR: Int = -0x1004D // 0xFF00FFB3, teal

    // ---- Status bar ----------------------------------------------------
    const val STATUSBAR_TINT_MODE: Int = 1
    const val STATUSBAR_TINT_CUSTOM_COLOR: Int = ACCENT_COLOR
    const val STATUSBAR_LINK_TO_CUSTOM_COLOR: Boolean = true
    const val STATUSBAR_COLORED_ICON: Boolean = false
    const val STATUSBAR_CLOCK_POSITION: Int = 0 // 0 = left
    const val STATUSBAR_CLOCK_CLICKABLE: Boolean = false
    const val STATUSBAR_CLOCK_CHIP_ENABLED: Boolean = false
    const val STATUSBAR_SWAP_CELLULAR_NETWORK_TYPE: Boolean = false

    // ---- Notifications ---------------------------------------------------
    const val NOTIFICATION_STYLE: Int = 12
    const val NOTIFICATION_TRANSPARENCY: Boolean = true
    const val FIX_NOTIFICATION_COLOR: Boolean = true
    const val FIX_NOTIFICATION_FOOTER_BUTTON_COLOR: Boolean = true
    const val ONGOING_ACTION_CHIP: Boolean = false

    // ---- Lockscreen clock ------------------------------------------------
    const val LOCKSCREEN_CLOCK_ENABLED: Boolean = true
    const val LOCKSCREEN_CLOCK_STYLE: Int = 56
    const val LOCKSCREEN_CLOCK_CUSTOM_COLOR_ENABLED: Boolean = true
    const val LOCKSCREEN_CLOCK_COLOR_ACCENT_PRIMARY: Int = ACCENT_COLOR
    const val LOCKSCREEN_CLOCK_COLOR_ACCENT_SECONDARY: Int = ACCENT_COLOR
    const val LOCKSCREEN_CLOCK_COLOR_ACCENT_TERTIARY: Int = ACCENT_COLOR
    const val LOCKSCREEN_CLOCK_COLOR_TEXT_PRIMARY: Int = Color.WHITE
    const val LOCKSCREEN_HIDE_CARRIER: Boolean = true
    const val LOCKSCREEN_HIDE_LOCK_ICON: Boolean = true

    // ---- Quick settings ----------------------------------------------------
    const val QUICK_SETTINGS_TRANSPARENCY: Boolean = true
    const val QS_PANEL_HIDE_CARRIER: Boolean = true
    // Deliberately no TABLET_HEADER / TABLET_LANDSCAPE — this drove the
    // landscape-only "qs_header_system_icons_area_height = 0" overlay that
    // caused the status bar clipping bug after a rotation-sensor blip.

    // ---- Battery ----------------------------------------------------------
    const val CUSTOM_BATTERY_STYLE: Int = 31
    const val CUSTOM_BATTERY_HIDE_BATTERY: Boolean = true
    const val CUSTOM_BATTERY_HIDE_PERCENTAGE: Boolean = false
    const val CUSTOM_BATTERY_WIDTH: Float = 10f
    const val CUSTOM_BATTERY_HEIGHT: Float = 12f
    const val CUSTOM_BATTERY_MARGIN_LEFT: Float = 5f
    const val CUSTOM_BATTERY_MARGIN_RIGHT: Float = 3f
    const val CUSTOM_BATTERY_FILL_COLOR: Int = Color.parseColor("#00F579")
    const val CUSTOM_BATTERY_FILL_GRAD_COLOR: Int = Color.parseColor("#0AF2E6")
    const val CUSTOM_BATTERY_CHARGING_COLOR: Int = Color.parseColor("#FF0045")
    const val CUSTOM_BATTERY_POWER_SAVE_FILL_COLOR: Int = Color.parseColor("#206E4B")
    const val CUSTOM_BATTERY_POWER_SAVE_INDICATOR_COLOR: Int = Color.parseColor("#61002C")

    // ---- Navigation bar ----------------------------------------------------
    const val NAVBAR_HIDE_PILL: Boolean = true
    const val NAVBAR_FULL_SCREEN_MODE: Boolean = true
    const val NAVBAR_IMMERSIVE_MODE: Boolean = false
    const val NAVBAR_GCAM_LAG_FIX: Boolean = true
    const val NAVBAR_DISABLE_LEFT_GESTURE: Boolean = true
    const val NAVBAR_HIDE_KEYBOARD_BUTTONS: Boolean = false

    // ---- Media player -------------------------------------------------------
    const val COMPACT_MEDIA_PLAYER: Boolean = true
    const val BLUR_MEDIA_PLAYER_ARTWORK: Boolean = true
    const val BLUR_MEDIA_PLAYER_ARTWORK_RADIUS: Float = 35f
    const val DISABLE_PROGRESS_WAVE: Boolean = true

    // ---- Volume panel -------------------------------------------------------
    const val VOLUME_PANEL_PERCENTAGE: Boolean = true
    const val VOLUME_PANEL_SAFETY_WARNING: Boolean = false

    // ---- Icon styles -------------------------------------------------------
    const val WIFI_ICON_STYLE: Int = 14
    const val CELLULAR_ICON_STYLE: Int = 20

    // ---- Global UI -----------------------------------------------------------
    const val UI_SCALE: Float = 0.8f
    const val TEXT_SCALE: Float = 1.3f
    const val UI_CORNER_RADIUS: Float = 23f

    // ---- Explicitly NOT ported --------------------------------------------
    // MONET_ACCENT / MONET_GRADIENT: handled by Colorblendr instead.
    // DUAL_STATUSBAR, NOTCH_BAR_KILLER, STATUSBAR_HEIGHT override: unused
    //   (height was already -1 / auto on the source device).
}
