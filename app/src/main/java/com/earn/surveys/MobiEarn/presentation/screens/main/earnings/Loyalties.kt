package com.earn.surveys.MobiEarn.presentation.screens.main.earnings

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.presentation.ads.InterstitialAdManager
import com.earn.surveys.MobiEarn.presentation.ads.NativeAdView
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.GeneralHeader
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun Loyalties(
    navController: NavController
) {
    var loading by remember { mutableStateOf(false) }
    var showFirstAd by remember { mutableStateOf(false) }
    var showSecondAd by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // Trigger second ad on screen entry (example)
    LaunchedEffect(Unit) {
        delay(2.seconds) // Delay to avoid immediate ad display
        showSecondAd = true
    }

    // Show interstitial ads using InterstitialAdManager
    InterstitialAdManager(
        modifier = Modifier.fillMaxSize(),
        onLoadingChanged = { isLoading -> loading = isLoading },
        onAdError = { error -> Toast.makeText(context, error, Toast.LENGTH_LONG).show() },
        firstAdTrigger = showFirstAd,
        secondAdTrigger = showSecondAd
    )

    // Main UI
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)
                    )
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GeneralHeader(navController = navController, title = "Loyalties")

        // Native ad and loyalty points
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NativeAdView()

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(4.dp, RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "You have 0 loyalties",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 20.sp
                )
                Text(
                    text = "Share your referral code with your friends to earn loyalty points",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
                DividerComponent(
                    thickness = 16.dp,
                    color = MaterialTheme.colorScheme.surface
                )
            }
        }

        // Redeem button
        Button(
            onClick = {
                // Placeholder for redemption logic
                if (true) { // Replace with actual validateFields() logic
                    showFirstAd = true // Trigger first ad after redemption attempt
                    Toast.makeText(context, "Redemption requested!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Not enough loyalty points", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clip(RoundedCornerShape(12.dp)),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            Text(
                text = "Redeem Your Loyalty Points",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}