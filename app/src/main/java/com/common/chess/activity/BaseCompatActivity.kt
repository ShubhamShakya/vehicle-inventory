package com.common.chess.activity

import android.content.Intent
import android.content.pm.ResolveInfo
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import com.common.chess.R
import com.common.chess.settingsModule.PreferenceHelper

open class BaseCompatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.statusBarColor = ContextCompat.getColor(this, R.color.colorStatusBar)
            window.navigationBarColor = ContextCompat.getColor(this, R.color.colorNavigationBar)
        }

        // Apply theme before calling super.onCreate() or setContentView()
        val isDarkModeEnabled = PreferenceHelper.isDarkModeEnabled(this)
        val mode = if (isDarkModeEnabled) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        AppCompatDelegate.setDefaultNightMode(mode)

        super.onCreate(savedInstanceState)

//        screenshotsDisable()

    }

    fun shareToGMail(email: String?, subject: String?) {
        val emailToSend = email?.takeIf { it.isNotEmpty() && it.lowercase() != "null" } ?: ""
        val subjectToSend = subject?.takeIf { it.isNotEmpty() && it.lowercase() != "null" } ?: ""

        val emailIntent = Intent(Intent.ACTION_SEND).apply {
            putExtra(Intent.EXTRA_EMAIL, arrayOf(emailToSend))
            putExtra(Intent.EXTRA_SUBJECT, subjectToSend)
            type = "text/plain"
//            putExtra(Intent.EXTRA_TEXT, content)
        }

        val pm = packageManager
        val matches = pm.queryIntentActivities(emailIntent, 0)
        var best: ResolveInfo? = null

        for (info in matches) {
            if (info.activityInfo.packageName.endsWith(".gm") || info.activityInfo.name.lowercase()
                    .contains("gmail")
            ) {
                best = info
                break // Stop after finding the best match
            }
        }

        best?.let {
            emailIntent.setClassName(it.activityInfo.packageName, it.activityInfo.name)
        }

        startActivity(emailIntent)
    }

    fun screenshotsDisable() {
        val params = window.attributes
        params.flags = params.flags or WindowManager.LayoutParams.FLAG_SECURE
        window.attributes = params
    }

    fun hideKeyboard() {
        val inputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        inputMethodManager.hideSoftInputFromWindow(currentFocus?.windowToken, 0)
    }
}