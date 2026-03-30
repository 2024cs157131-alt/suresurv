package com.earn.surveys.MobiEarn.presentation.ads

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
import com.earn.surveys.MobiEarn.R

/**
 * Pangle App Open ad manager for MobiEarn survey screens.
 * Used in SurveyEarnActivity when app comes to foreground.
 */
class SurveyAppOpenAdManager(private val application: Application) :
    Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    private var appOpenAd: PAGAppOpenAd? = null
    private var currentActivity: Activity? = null
    private var isLoadingAd = false
    private var isShowingAd = false

    companion object {
        private const val TAG = "SurveyAppOpenAd"
    }

    init {
        application.registerActivityLifecycleCallbacks(this)
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
    }

    override fun onStart(owner: LifecycleOwner) {
        showAdIfAvailable()
    }

    fun loadAd() {
        if (isLoadingAd || appOpenAd != null) return
        isLoadingAd = true
        val request = PAGAppOpenRequest()
        PAGAppOpenAd.loadAd(
            application.getString(R.string.pangle_app_open_id),
            request,
            object : PAGAppOpenAdLoadListener {
                override fun onError(code: Int, message: String) {
                    Log.e(TAG, "Failed to load: $code $message")
                    isLoadingAd = false
                }
                override fun onAdLoaded(ad: PAGAppOpenAd) {
                    Log.d(TAG, "Loaded")
                    appOpenAd = ad
                    isLoadingAd = false
                }
            }
        )
    }

    fun showAdIfAvailable(onComplete: (() -> Unit)? = null) {
        if (isShowingAd) { onComplete?.invoke(); return }
        if (appOpenAd == null) { loadAd(); onComplete?.invoke(); return }
        appOpenAd?.setAdInteractionListener(object : PAGAppOpenAdInteractionListener {
            override fun onAdShowed() { isShowingAd = true }
            override fun onAdClicked() {}
            override fun onAdDismissed() {
                isShowingAd = false
                appOpenAd = null
                loadAd()
                onComplete?.invoke()
            }
        })
        currentActivity?.let { appOpenAd?.show(it) }
    }

    override fun onActivityStarted(a: Activity) { if (!isShowingAd) currentActivity = a }
    override fun onActivityResumed(a: Activity) { if (!isShowingAd) currentActivity = a }
    override fun onActivityDestroyed(a: Activity) { if (currentActivity == a) currentActivity = null }
    override fun onActivityCreated(a: Activity, b: Bundle?) {}
    override fun onActivityStopped(a: Activity) {}
    override fun onActivityPaused(a: Activity) {}
    override fun onActivitySaveInstanceState(a: Activity, b: Bundle) {}
}
