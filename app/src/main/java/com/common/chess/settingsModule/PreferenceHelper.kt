package com.common.chess.settingsModule

import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager

object PreferenceHelper {
    private const val DARK_MODE_ENABLED = "dark_mode_enabled"

    private fun getPreferences(context: Context): SharedPreferences {
        return PreferenceManager.getDefaultSharedPreferences(context)
    }

    fun isDarkModeEnabled(context: Context): Boolean {
        return getPreferences(context).getBoolean(DARK_MODE_ENABLED, false)
    }

    fun setDarkModeEnabled(context: Context, isEnabled: Boolean) {
        getPreferences(context).edit().putBoolean(DARK_MODE_ENABLED, isEnabled).apply()
    }
}
