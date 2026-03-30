package com.earn.surveys.MobiEarn.ui

import android.app.Activity
import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.annotation.Keep
import androidx.appcompat.app.AppCompatActivity
import com.earn.surveys.MobiEarn.CricfyApp
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.databinding.ActivityWebBinding
import com.earn.surveys.MobiEarn.utils.AdManager
import com.google.android.play.core.review.ReviewManagerFactory
import com.onesignal.OneSignal

// Pangle Banner imports
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

class WebActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWebBinding
    private val client = OkHttpClient()
    private var internalHost: String? = null

    // Page counter for interstitial
    private val INTERSTITIAL_EVERY_N_PAGES = 3
    private var pageLoadCount = 0
    private var interstitialSlotId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWebBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Banner strip hidden until Pangle confirms a fill
        binding.bannerContainer.visibility = View.GONE

        // Configure WebView
        binding.webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            loadWithOverviewMode = true
            useWideViewPort = true
            setSupportMultipleWindows(true)
        }

        // JavaScript bridge
        binding.webView.addJavascriptInterface(WebAppInterface(this), "Android")

        // WebViewClient with page-load counter
        binding.webView.webViewClient = object : WebViewClient() {

            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                if (url.startsWith("market://") ||
                    url.startsWith("intent://") ||
                    url.contains("play.google.com/store/apps") ||
                    url.startsWith("tel:") ||
                    url.startsWith("mailto:") ||
                    url.startsWith("whatsapp:")
                ) {
                    openExternalApp(url)
                    return true
                }
                return false
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                pageLoadCount++
                Log.d("WebActivity", "Page #$pageLoadCount loaded: $url")

                if (pageLoadCount % INTERSTITIAL_EVERY_N_PAGES == 0 && interstitialSlotId.isNotEmpty()) {
                    AdManager.loadInterstitial(
                        this@WebActivity,
                        interstitialSlotId,
                        onDismissed = { /* resume browsing */ }
                    )
                }
            }
        }

        // Fetch remote config → load URL + banner + optional promo
        fetchUrlAndLoad()

        // Back press handler
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val currentUrl = binding.webView.url
                val currentHost = if (currentUrl != null) Uri.parse(currentUrl).host else null
                if (internalHost != null && currentHost != null &&
                    !currentHost.contains(internalHost!!)
                ) {
                    finish(); return
                }
                if (binding.webView.canGoBack()) binding.webView.goBack()
                else showExitDialog()
            }
        })

        requestOneSignalPermission()
        requestInAppReview()
    }

    // =========================================================
    // Bottom Banner — loaded directly via Pangle API so we can
    // control the exact container (bannerInner inside bannerContainer)
    // =========================================================
    private fun loadBottomBanner(slotId: String) {
        val request = PAGBannerRequest(PAGBannerSize.BANNER_W_320_H_50)

        PAGBannerAd.loadAd(slotId, request, object : PAGBannerAdLoadListener {
            override fun onError(code: Int, msg: String?) {
                Log.e("WebActivity", "Banner failed: $code $msg")
                runOnUiThread { binding.bannerContainer.visibility = View.GONE }
            }

            override fun onAdLoaded(bannerAd: PAGBannerAd?) {
                if (bannerAd == null || isFinishing || isDestroyed) return
                runOnUiThread {
                    try {
                        // Target the inner FrameLayout, not the outer strip
                        val innerFrame = findViewById<FrameLayout>(R.id.bannerInner)
                        innerFrame.removeAllViews()
                        innerFrame.addView(bannerAd.bannerView)
                        // Now reveal the whole styled banner strip
                        binding.bannerContainer.visibility = View.VISIBLE
                        Log.d("WebActivity", "Banner shown at bottom")
                    } catch (e: Exception) {
                        Log.e("WebActivity", "Banner attach error", e)
                    }
                }
            }
        })
    }

    // =========================================================
    // OneSignal permission
    // =========================================================
    private fun requestOneSignalPermission() {
        CoroutineScope(Dispatchers.Main).launch {
            repeat(10) {
                if ((application as CricfyApp).isOneSignalReady) return@repeat
                delay(500)
            }
            try {
                if (OneSignal.User.pushSubscription.optedIn != true) {
                    OneSignal.Notifications.requestPermission(true)
                    Log.d("OneSignal", "Permission requested")
                } else {
                    Log.d("OneSignal", "Already subscribed")
                }
            } catch (e: Exception) {
                Log.e("OneSignal", "Permission request failed", e)
            }
        }
    }

    // =========================================================
    // In-App Review (once per install, delayed 4 s)
    // =========================================================
    private fun requestInAppReview() {
        CoroutineScope(Dispatchers.Main).launch {
            delay(4000)
            if (isFinishing || isDestroyed) return@launch
            val prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)
            if (prefs.getBoolean("has_rated", false)) return@launch

            val manager = ReviewManagerFactory.create(this@WebActivity)
            manager.requestReviewFlow().addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    manager.launchReviewFlow(this@WebActivity, task.result)
                        .addOnCompleteListener {
                            prefs.edit().putBoolean("has_rated", true).apply()
                            Log.d("InAppReview", "Review flow completed")
                        }
                } else {
                    Log.e("InAppReview", "Review request failed")
                }
            }
        }
    }

    // =========================================================
    // JavaScript Interface
    // =========================================================
    @Keep
    inner class WebAppInterface(private val context: Context) {
        @JavascriptInterface
        fun showRateUs() {
            runOnUiThread {
                val prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)
                if (prefs.getBoolean("has_rated", false)) return@runOnUiThread
                val manager = ReviewManagerFactory.create(context)
                manager.requestReviewFlow().addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        manager.launchReviewFlow(context as Activity, task.result)
                            .addOnCompleteListener {
                                prefs.edit().putBoolean("has_rated", true).apply()
                            }
                    }
                }
            }
        }
    }

    // =========================================================
    // JSON Fetch → load URL + banner + optional promo dialog
    // =========================================================
    private fun fetchUrlAndLoad() {
        val jsonUrl = getString(R.string.json_config_url)
        interstitialSlotId = getString(R.string.id_interstitial_slide)
        val bannerSlotId   = getString(R.string.id_banner_web)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = client.newCall(Request.Builder().url(jsonUrl).build()).execute()
                val jsonStr  = response.body?.string()

                if (jsonStr != null) {
                    val json  = JSONObject(jsonStr)
                    val url   = json.optString("url", "https://www.google.com")
                    try { internalHost = Uri.parse(url).host } catch (e: Exception) { internalHost = null }

                    val showAd = json.optBoolean("show_ad", true)
                    val pTitle = json.optString("promo_title",  "SurveyIss - Earn Cash")
                    val pDesc  = json.optString("promo_desc",   "Watch Premium Matches & Earn Real Money.")
                    val pBtn   = json.optString("promo_button", "INSTALL NOW")
                    val pLink  = json.optString("promo_link",   packageName)

                    withContext(Dispatchers.Main) {
                        if (!isFinishing && !isDestroyed) {
                            binding.webView.loadUrl(url)
                            loadBottomBanner(bannerSlotId)       // ← bottom banner
                            if (showAd) showCustomPromoDialog(pTitle, pDesc, pBtn, pLink)
                        }
                    }
                }
            } catch (e: Exception) { e.printStackTrace() }
        }
    }

    // =========================================================
    // Promo Dialog
    // =========================================================
    private fun showCustomPromoDialog(
        titleText: String, descText: String,
        btnText: String,   targetLink: String
    ) {
        if (isFinishing || isDestroyed) return
        val dialog = Dialog(this)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setContentView(R.layout.dialog_promo)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.90).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        dialog.setCancelable(true)

        dialog.findViewById<TextView>(R.id.promo_title)?.text = titleText
        dialog.findViewById<TextView>(R.id.promo_desc)?.text  = descText
        dialog.findViewById<Button>(R.id.promo_btn)?.text     = btnText

        val openPromo: () -> Unit = {
            try {
                val intent = if (targetLink.startsWith("http") || targetLink.startsWith("market://"))
                    Intent(Intent.ACTION_VIEW, Uri.parse(targetLink))
                else
                    Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$targetLink"))
                startActivity(intent)
            } catch (e: Exception) {
                if (!targetLink.startsWith("http")) {
                    try { startActivity(Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://play.google.com/store/apps/details?id=$targetLink")))
                    } catch (e2: Exception) { e2.printStackTrace() }
                }
            }
            dialog.dismiss()
        }
        dialog.findViewById<ImageView>(R.id.btn_close_promo)?.setOnClickListener { dialog.dismiss() }
        dialog.findViewById<Button>(R.id.promo_btn)?.setOnClickListener { openPromo() }
        dialog.findViewById<ImageView>(R.id.promo_icon)?.setOnClickListener { openPromo() }
        dialog.show()
    }

    // =========================================================
    // Helpers
    // =========================================================
    private fun openExternalApp(url: String) {
        try { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
        catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "Application not found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showExitDialog() {
        if (isFinishing || isDestroyed) return
        val dialogView = layoutInflater.inflate(R.layout.dialog_exit, null)
        val dialog = Dialog(this)
        dialog.setContentView(dialogView)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.90).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        dialogView.findViewById<FrameLayout>(R.id.dialogAdContainer)?.let { c ->
            try { AdManager.loadNative(this, getString(R.string.id_native_exit), c) }
            catch (e: Exception) { /* ignore */ }
        }
        dialogView.findViewById<Button>(R.id.btnExit)?.setOnClickListener { finishAffinity() }
        dialogView.findViewById<Button>(R.id.btnCancel)?.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    override fun onDestroy() {
        binding.webView.loadUrl("about:blank")
        binding.webView.stopLoading()
        binding.webView.clearHistory()
        binding.webView.removeAllViews()
        binding.webView.destroy()
        super.onDestroy()
    }
}