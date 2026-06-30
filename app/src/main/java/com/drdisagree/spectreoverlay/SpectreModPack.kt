package com.drdisagree.spectreoverlay

import android.content.Context
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam

/**
 * Trimmed from Iconify's ModPack.kt. updatePrefs() is gone entirely —
 * there is nothing to update, everything comes from Config.kt and is
 * read exactly once at handleLoadPackage() time.
 */
abstract class SpectreModPack(private val context: Context) {

    protected val mContext: Context get() = context

    abstract fun handleLoadPackage(loadPackageParam: LoadPackageParam)
}
