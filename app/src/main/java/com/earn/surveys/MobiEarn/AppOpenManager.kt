package com.earn.surveys.MobiEarn

import android.app.Activity
import android.app.Application
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest
import com.earn.surveys.MobiEarn.ui.SplashActivity

class AppOpenManager(private val myApplication: Application) : Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    private var appOpenAd: PAGAppOpenAd? = null
    private var isAdLoading = false
    private var isShowingAd = false
    private var currentActivity: Activity? = null

    init {
        // 1. Monitor Activity Lifecycle to keep track of currentActivity
        myApplication.registerActivityLifecycleCallbacks(this)

        // 2. Monitor Process Lifecycle to detect Background -> Foreground
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
    }

    // =========================================================
    // LifecycleObserver: Called when App comes to Foreground
    // =========================================================
    override fun onStart(owner: LifecycleOwner) {
        showAdIfAvailable()
    }

    fun loadAd() {
        if (isAdAvailable() || isAdLoading) return

        isAdLoading = true
        val request = PAGAppOpenRequest()

        PAGAppOpenAd.loadAd(
            myApplication.getString(R.string.id_splash_open),
            request,
            object : PAGAppOpenAdLoadListener {
                override fun onError(code: Int, message: String) {
                    Log.e("AppOpenManager", "Failed to load Ad: $code $message")
                    isAdLoading = false
                }

                override fun onAdLoaded(ad: PAGAppOpenAd) {
                    Log.d("AppOpenManager", "Ad Loaded Successfully")
                    appOpenAd = ad
                    isAdLoading = false
                }
            }
        )
    }

    /**
     * Shows ad.
     * @param onComplete: Callback used mainly by SplashActivity to know when to proceed.
     */
    fun showAdIfAvailable(onComplete: (() -> Unit)? = null) {
        // 1. Prevent showing if ad is already displaying
        if (isShowingAd) {
            onComplete?.invoke()
            return
        }

        // 2. Prevent automatic showing if we are currently on the Splash Screen
        // (SplashActivity handles the call manually, so we don't want the automatic listener to interfere)
        if (currentActivity is SplashActivity && onComplete == null) {
            return
        }

        // 3. If no ad is ready, load one for next time
        if (!isAdAvailable()) {
            loadAd()
            onComplete?.invoke()
            return
        }

        appOpenAd?.setAdInteractionListener(object : PAGAppOpenAdInteractionListener {
            override fun onAdShowed() {
                isShowingAd = true
            }
            override fun onAdClicked() {}
            override fun onAdDismissed() {
                isShowingAd = false
                appOpenAd = null
                loadAd() // Pre-load next ad
                onComplete?.invoke()
            }
        })

        currentActivity?.let {
            appOpenAd?.show(it)
        }
    }

    fun isAdAvailable(): Boolean {
        return appOpenAd != null
    }

    // =========================================================
    // ActivityLifecycleCallbacks (To track current Activity)
    // =========================================================
    override fun onActivityStarted(activity: Activity) {
        currentActivity = activity
    }

    override fun onActivityResumed(activity: Activity) {
        currentActivity = activity
    }

    override fun onActivityDestroyed(activity: Activity) {
        if (currentActivity == activity) {
            currentActivity = null
        }
    }

    // Unused
    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
    override fun onActivityStopped(activity: Activity) {}
    override fun onActivityPaused(activity: Activity) {}
    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}
}