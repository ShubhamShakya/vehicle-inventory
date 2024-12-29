package com.common.chess.settingsModule

data class SettingsItem(
    val iconResId: Int,
    val title: String,
    val description: String? = null,
    var isChecked: Boolean? = false
)
