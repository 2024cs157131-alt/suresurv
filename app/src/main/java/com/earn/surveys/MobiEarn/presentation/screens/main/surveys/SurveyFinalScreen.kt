package com.earn.surveys.MobiEarn.presentation.screens.main.surveys

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.ads.BannerAd
import com.earn.surveys.MobiEarn.presentation.ads.InterstitialAdManager
import com.earn.surveys.MobiEarn.presentation.ads.NativeAdView
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun SurveyFinalScreen(
    navController: NavController,
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    var loading by remember { mutableStateOf(false) }
    var showFirstAd by remember { mutableStateOf(false) }
    var showSecondAd by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val surveyAmount by dataStoreViewModel.getSurveyAmount().collectAsState(initial = "")

    // Trigger second ad on screen entry (example)
    LaunchedEffect(Unit) {
        delay(2.seconds) // Delay to avoid immediate ad display
        showSecondAd = true
    }

    // Handle back press
    BackHandler(enabled = true) {
        navController.popBackStack(NavigationRoutes.StartSurvey.navigationRoute, true)
        navController.navigate(NavigationRoutes.Home.navigationRoute)
    }

    // Interstitial ads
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
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Banner ad
        BannerAd()

        // Congratulatory message
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(4.dp, RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.coins_falling),
                    contentDescription = "Coins falling animation",
                    modifier = Modifier.size(150.dp)
                )
                Text(
                    text = if (surveyAmount.isNotEmpty()) "Congratulations! You have earned Ksh $surveyAmount" else "Congratulations! You have earned a reward!",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp
                )
            }
        }

        // Native ad
        NativeAdView()

        // Continue button
        AnimatedVisibility(
            visible = true,
            enter = scaleIn(initialScale = 0.8f) + fadeIn(),
            exit = scaleOut(targetScale = 0.8f) + fadeOut()
        ) {
            Button(
                onClick = {
                    Toast.makeText(context, "Continue clicked", Toast.LENGTH_SHORT).show()
                    showFirstAd = true // Trigger first ad before navigating
                    navController.popBackStack(NavigationRoutes.StartSurvey.navigationRoute, true)
                    navController.navigate(NavigationRoutes.Home.navigationRoute)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .height(56.dp)
                    .clip(RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary.takeIf { it != Color.Transparent } ?: Color(0xFF6200EE),
                    contentColor = MaterialTheme.colorScheme.onPrimary.takeIf { it != Color.Transparent } ?: Color.White
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = "Continue",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }
    }
}