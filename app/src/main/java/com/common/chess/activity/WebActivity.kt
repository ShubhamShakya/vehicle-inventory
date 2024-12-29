package com.common.chess.activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.common.chess.R
import com.common.chess.databinding.ActivityWebBinding

class WebActivity : BaseCompatActivity() {

    private lateinit var binding: ActivityWebBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWebBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get the URL passed via Intent
        val url = intent.getStringExtra("URL")

        // Initialize WebView
        binding.webView.webViewClient = WebViewClient()

        // Enable JavaScript (optional if the page requires it)
        binding.webView.settings.javaScriptEnabled = true

        binding.webView.webViewClient = object : WebViewClient() {
            @Deprecated("Deprecated in Java")
            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                if (url != null && url.startsWith("mailto:")) {
                    // Handle the email link
                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                        data = Uri.parse(url) // This will ensure only email apps handle this
                    }
                    startActivity(intent)
                    return true // Indicate that the link was handled
                }
                return false // Use default behavior for other URLs
            }
        }

        // Load the provided URL
        if (url != null) {
            binding.webView.loadUrl(url)
        } else {
            Toast.makeText(this, "URL is null", Toast.LENGTH_SHORT).show()
        }
    }
}