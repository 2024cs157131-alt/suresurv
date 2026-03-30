package com.earn.surveys.MobiEarn.presentation.ads

import android.util.Log
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize
import com.earn.surveys.MobiEarn.R

private const val TAG = "PangleBanner"

@Composable
fun BannerAd(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    AndroidView(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        factory = { ctx ->
            FrameLayout(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )

                val slotId = ctx.getString(R.string.pangle_banner_id)
                val request = PAGBannerRequest(PAGBannerSize.BANNER_W_320_H_50)

                PAGBannerAd.loadAd(slotId, request, object : PAGBannerAdLoadListener {
                    override fun onError(code: Int, msg: String?) {
                        Log.e(TAG, "Banner load failed: $code $msg")
                    }

                    override fun onAdLoaded(bannerAd: PAGBannerAd?) {
                        if (bannerAd != null) {
                            Log.d(TAG, "Banner loaded")
                            removeAllViews()
                            addView(bannerAd.bannerView)
                        }
                    }
                })
            }
        }
    )
}
