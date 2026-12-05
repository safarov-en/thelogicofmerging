package com.elkhan.thelogicofmerging.presentation

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.webkit.ConsoleMessage
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import com.elkhan.thelogicofmerging.R
import com.elkhan.thelogicofmerging.databinding.ActivityMainBinding
import com.elshad.bannerad.BannerAdManager
import com.elkhan.thelogicofmerging.presentation.common.BaseActivity
import com.elkhan.thelogicofmerging.presentation.common.getColorCompat
import com.elkhan.thelogicofmerging.presentation.common.hideSystemUi
import java.util.Locale

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var bannerAdManager: BannerAdManager

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bannerAdManager = activityScope().getInstance(BannerAdManager::class.java)

        window.hideSystemUi()

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
            val mainHandler = Handler(Looper.getMainLooper())

            @Suppress("DEPRECATION")
            window.decorView.setOnSystemUiVisibilityChangeListener { visibility ->
                if (visibility and View.SYSTEM_UI_FLAG_HIDE_NAVIGATION == 0) {
                    mainHandler.postDelayed({ window.hideSystemUi() }, 3000)
                }
            }
        }

        setupWebView()
        bannerAdManager.attach(this, binding.banner)
    }

    override fun onStart() {
        super.onStart()
        window.hideSystemUi()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            window.hideSystemUi()
        }
    }

    private fun setupWebView() {
        binding.webView.webChromeClient = object : WebChromeClient() {
            override fun onConsoleMessage(consoleMessage: ConsoleMessage): Boolean {
                val message = "JS Error: ${consoleMessage.message()} -- From line " +
                        "${consoleMessage.lineNumber()} of ${consoleMessage.sourceId()}"

                Log.e("WebView_JS", message) // Выведет красным в Logcat
                return true
            }
        }
        binding.webView.apply {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                setRendererPriorityPolicy(WebView.RENDERER_PRIORITY_IMPORTANT, false)
            }

            setBackgroundColor(getColorCompat(R.color.colorPrimary))

            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowFileAccess = true
            settings.allowContentAccess = true

            settings.allowFileAccessFromFileURLs = true
            settings.allowUniversalAccessFromFileURLs = true

            addJavascriptInterface(AppConfig(context), "AppConfig")

            webViewClient = WebViewClient()

            loadUrl("file:///android_asset/www/index.html")
        }
    }

    private class AppConfig(context: Context) {

        @JavascriptInterface
        fun getLanguage(): String {
            return Locale.getDefault().toLanguageTag()
        }
    }
}