package com.earn.surveys.MobiEarn.presentation.ads

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.bumptech.glide.Glide
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest
import com.earn.surveys.MobiEarn.R

private const val TAG = "PangleNative"

@Composable
fun NativeAdView() {
    val context = LocalContext.current
    var loadedAd by remember { mutableStateOf<PAGNativeAd?>(null) }
    var isAdLoaded by remember { mutableStateOf(false) }

    DisposableEffect(context) {
        val request = PAGNativeRequest()
        PAGNativeAd.loadAd(
            context.getString(R.string.pangle_native_id),
            request,
            object : PAGNativeAdLoadListener {
                override fun onError(code: Int, message: String) {
                    Log.e(TAG, "Native ad failed to load: $code $message")
                    isAdLoaded = false
                }

                override fun onAdLoaded(ad: PAGNativeAd) {
                    Log.d(TAG, "Native ad loaded")
                    loadedAd = ad
                    isAdLoaded = true
                }
            }
        )

        onDispose {
            Log.d(TAG, "Disposing native ad")
            loadedAd = null
            isAdLoaded = false
        }
    }

    if (isAdLoaded && loadedAd != null) {
        PangleNativeAdComposable(nativeAd = loadedAd!!)
    } else {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Text("Loading ad...")
        }
    }
}

@Composable
fun PangleNativeAdComposable(nativeAd: PAGNativeAd) {
    val context = LocalContext.current

    AndroidView(
        modifier = Modifier.fillMaxWidth(),
        factory = { ctx ->
            val container = FrameLayout(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }

            val data = nativeAd.nativeAdData
            if (data != null) {
                val adView = LayoutInflater.from(ctx).inflate(
                    R.layout.native_ad_layout, container, false
                )

                val iconView = adView.findViewById<ImageView>(R.id.ad_app_icon)
                val titleView = adView.findViewById<TextView>(R.id.ad_headline)
                val descView = adView.findViewById<TextView>(R.id.ad_body)
                val advertiserView = adView.findViewById<TextView>(R.id.ad_advertiser)
                val ctaView = adView.findViewById<Button>(R.id.ad_call_to_action)

                titleView?.text = data.title
                descView?.text = data.description
                ctaView?.text = data.buttonText
                advertiserView?.text = data.title

                if (data.icon?.imageUrl != null) {
                    try {
                        Glide.with(ctx).load(data.icon.imageUrl).into(iconView)
                        iconView?.visibility = View.VISIBLE
                    } catch (e: Exception) {
                        iconView?.setImageResource(R.mipmap.ic_launcher)
                    }
                } else {
                    iconView?.setImageResource(R.mipmap.ic_launcher)
                }

                container.addView(adView)

                val clickableViews = listOf<View>(adView, ctaView, iconView).filterNotNull()
                val creativeViews = listOf<View>(ctaView).filterNotNull()

                nativeAd.registerViewForInteraction(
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

            container
        }
    )
}
