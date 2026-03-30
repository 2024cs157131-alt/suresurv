package com.earn.surveys.MobiEarn.presentation.ads

import android.app.Activity
import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest
import com.earn.surveys.MobiEarn.R

private const val TAG = "PangleInterstitial"

@Composable
fun InterstitialAd(
    adUnitId: String,
    loadingState: Boolean,
    onLoadingChanged: (Boolean) -> Unit,
    onAdError: (String) -> Unit = {},
    triggerShow: Boolean = false
) {
    val context = LocalContext.current
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(triggerShow) {
        if (triggerShow) {
            onLoadingChanged(true)
            val request = PAGInterstitialRequest()

            PAGInterstitialAd.loadAd(adUnitId, request, object : PAGInterstitialAdLoadListener {
                override fun onError(code: Int, message: String) {
                    Log.e(TAG, "Interstitial failed to load: $code $message")
                    errorMessage = "Failed to load ad: $message"
                    onLoadingChanged(false)
                    onAdError("Failed to load ad: $message")
                }

                override fun onAdLoaded(ad: PAGInterstitialAd) {
                    Log.d(TAG, "Interstitial loaded")
                    onLoadingChanged(false)

                    ad.setAdInteractionListener(object : PAGInterstitialAdInteractionListener {
                        override fun onAdShowed() {
                            Log.d(TAG, "Interstitial showed")
                        }

                        override fun onAdClicked() {
                            Log.d(TAG, "Interstitial clicked")
                        }

                        override fun onAdDismissed() {
                            Log.d(TAG, "Interstitial dismissed")
                        }
                    })

                    val activity = context as? Activity
                    if (activity != null && !activity.isFinishing && !activity.isDestroyed) {
                        ad.show(activity)
                    }
                }
            })
        }
    }

    AnimatedVisibility(
        visible = loadingState || errorMessage != null,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.8f)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .size(200.dp, 150.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .shadow(8.dp, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                if (errorMessage != null) {
                    Text(
                        text = errorMessage ?: "Error loading ad",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                } else {
                    CircularProgressIndicator(
                        modifier = Modifier.size(40.dp),
                        color = MaterialTheme.colorScheme.primary,
                        strokeWidth = 4.dp
                    )
                    Text(
                        text = stringResource(R.string.loading_ad_text, "Loading Ad..."),
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun InterstitialAdManager(
    modifier: Modifier = Modifier,
    onLoadingChanged: (Boolean) -> Unit = {},
    onAdError: (String) -> Unit = {},
    firstAdTrigger: Boolean = false,
    secondAdTrigger: Boolean = false
) {
    val context = LocalContext.current
    var firstAdLoading by remember { mutableStateOf(false) }
    var secondAdLoading by remember { mutableStateOf(false) }

    InterstitialAd(
        adUnitId = context.getString(R.string.pangle_interstitial_id_1),
        loadingState = firstAdLoading,
        onLoadingChanged = { isLoading ->
            firstAdLoading = isLoading
            onLoadingChanged(isLoading || secondAdLoading)
        },
        onAdError = onAdError,
        triggerShow = firstAdTrigger
    )

    InterstitialAd(
        adUnitId = context.getString(R.string.pangle_interstitial_id_2),
        loadingState = secondAdLoading,
        onLoadingChanged = { isLoading ->
            secondAdLoading = isLoading
            onLoadingChanged(firstAdLoading || isLoading)
        },
        onAdError = onAdError,
        triggerShow = secondAdTrigger
    )
}
