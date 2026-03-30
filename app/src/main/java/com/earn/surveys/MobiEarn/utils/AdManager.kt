package com.earn.surveys.MobiEarn.utils

import android.app.Activity
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.earn.surveys.MobiEarn.R

// Pangle Imports (Banner, Interstitial, Native ONLY)
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest

object AdManager {

    private const val TAG = "AdManager"

    // ==========================================
    // 1. INTERSTITIAL AD (Full Screen)
    // ==========================================
    fun loadInterstitial(activity: Activity, slotId: String, onDismissed: () -> Unit) {
        val request = PAGInterstitialRequest()
        PAGInterstitialAd.loadAd(slotId, request, object : PAGInterstitialAdLoadListener {
            override fun onError(code: Int, message: String) {
                Log.e(TAG, "Interstitial Load Failed: $code $message")
                onDismissed()
            }

            override fun onAdLoaded(ad: PAGInterstitialAd) {
                ad.setAdInteractionListener(object : PAGInterstitialAdInteractionListener {
                    override fun onAdShowed() {}
                    override fun onAdClicked() {}
                    override fun onAdDismissed() {
                        onDismissed()
                    }
                })

                if (!activity.isFinishing && !activity.isDestroyed) {
                    ad.show(activity)
                } else {
                    onDismissed()
                }
            }
        })
    }

    // ==========================================
    // 2. NATIVE AD (Custom Layout)
    // ==========================================
    fun loadNative(activity: Activity, slotId: String, container: ViewGroup) {
        val request = PAGNativeRequest()
        PAGNativeAd.loadAd(slotId, request, object : PAGNativeAdLoadListener {
            override fun onError(code: Int, message: String) {
                Log.e(TAG, "Native Load Failed: $code $message")
                container.visibility = View.GONE
            }

            override fun onAdLoaded(ad: PAGNativeAd) {
                if (activity.isDestroyed || activity.isFinishing) return

                val data = ad.nativeAdData ?: return
                container.visibility = View.VISIBLE
                container.removeAllViews()

                val inflater = LayoutInflater.from(activity)
                val adView = inflater.inflate(R.layout.item_native_ad, container, false)

                val iconView = adView.findViewById<ImageView>(R.id.ad_icon)
                val titleView = adView.findViewById<TextView>(R.id.ad_title)
                val descView = adView.findViewById<TextView>(R.id.ad_desc)
                val btnView = adView.findViewById<Button>(R.id.ad_button)

                titleView.text = data.title
                descView.text = data.description
                btnView.text = data.buttonText

                if (data.icon != null && data.icon.imageUrl != null) {
                    try {
                        Glide.with(activity).load(data.icon.imageUrl).into(iconView)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } else {
                    iconView.setImageResource(R.mipmap.ic_launcher)
                }

                container.addView(adView)

                // Register Interaction
                val clickableViews = listOf<View>(adView, btnView, iconView)
                val creativeViews = listOf<View>(btnView)

                ad.registerViewForInteraction(
                    container,
                    clickableViews,
                    creativeViews,
                    null,
                    object : PAGNativeAdInteractionListener {
                        override fun onAdShowed() {}
                        override fun onAdClicked() {}
                        override fun onAdDismissed() {}
                    }
                )
            }
        })
    }

    // ==========================================
    // 3. BANNER AD
    // ==========================================
    fun loadBanner(activity: Activity, slotId: String, container: ViewGroup) {
        val request = PAGBannerRequest(PAGBannerSize.BANNER_W_320_H_50)

        PAGBannerAd.loadAd(slotId, request, object : PAGBannerAdLoadListener {
            override fun onError(code: Int, msg: String?) {
                Log.e(TAG, "Banner Load Failed: $code $msg")
                container.visibility = View.GONE
            }

            override fun onAdLoaded(bannerAd: PAGBannerAd?) {
                if (bannerAd != null && !activity.isFinishing && !activity.isDestroyed) {
                    container.visibility = View.VISIBLE
                    container.removeAllViews()
                    container.addView(bannerAd.bannerView)
                }
            }
        })
    }
}