package com.common.chess.modules.vehicleSetup

import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.max

open class BaseCompatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        this.enableEdgeToEdge()
        // Add this before super.onCreate()
        window.setSoftInputMode(
            WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE or
                    WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN
        )
        // For Android 15+ compatibility
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(false)
        }
        super.onCreate(savedInstanceState)


        // Apply insets after layout is set
        ViewCompat.setOnApplyWindowInsetsListener(
            window.decorView
        ) { v: View?, insets: WindowInsetsCompat ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())

            // This applies padding to content view so it avoids the system bars
            val content = findViewById<View>(android.R.id.content)
            content?.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,  //                                systemBars.bottom
                max(systemBars.bottom.toDouble(), imeInsets.bottom.toDouble()).toInt()
            )
            insets
        }
    }
}