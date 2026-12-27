package com.behnamuix.torobpay

import android.annotation.SuppressLint
import android.content.ClipData
import android.content.ClipboardManager
import android.os.Bundle
import android.webkit.*
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {
    private lateinit var page: WebView
    inner class CopyBridge {
        @JavascriptInterface
        fun copyPrice(value: String) {
            if (!value.matches(Regex("[0-9]{1,24}"))) return
            runOnUiThread {
                getSystemService(ClipboardManager::class.java)
                    .setPrimaryClip(ClipData.newPlainText("قیمت فروش", value))
            }
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        page = WebView(this)
        ViewCompat.setOnApplyWindowInsetsListener(page) { v, insets ->
            val mask = WindowInsetsCompat.Type.systemBars() or
                WindowInsetsCompat.Type.displayCutout() or WindowInsetsCompat.Type.ime()
            val p = insets.getInsets(mask)
            v.setPadding(p.left, p.top, p.right, p.bottom)
            insets
        }
        setContentView(page)
        with(page.settings) {
            allowFileAccess = false
            allowContentAccess = false
            blockNetworkLoads = true
            domStorageEnabled = true
            javaScriptEnabled = true
        }
        page.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest) = true
        }
        page.addJavascriptInterface(CopyBridge(), "AndroidCopy")
        val html = assets.open("TorobPay.html").bufferedReader().use { it.readText() }
        page.loadDataWithBaseURL("https://appassets.androidplatform.net/", html, "text/html", "UTF-8", null)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                page.evaluateJavascript("(function(){var d=document.querySelector('dialog[open]');if(d)d.close();return !!d})()") {
                    if (it != "true") finish()
                }
            }
        })
    }

    override fun onDestroy() {
        page.removeJavascriptInterface("AndroidCopy")
        (page.parent as? android.view.ViewGroup)?.removeView(page)
        page.destroy()
        super.onDestroy()
    }
}
