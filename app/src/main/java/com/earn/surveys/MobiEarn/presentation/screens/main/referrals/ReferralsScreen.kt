package com.earn.surveys.MobiEarn.presentation.screens.main.referrals

import android.content.Intent
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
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
import androidx.compose.ui.platform.ClipboardManager
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.ads.BannerAd
import com.earn.surveys.MobiEarn.presentation.ads.InterstitialAdManager
import com.earn.surveys.MobiEarn.presentation.ads.NativeAdView
import com.earn.surveys.MobiEarn.presentation.composables.components.ScreensHeader
import com.earn.surveys.MobiEarn.presentation.composables.components.SocialMediaIconHolder
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import kotlinx.coroutines.delay
import java.util.Locale
import kotlin.time.Duration.Companion.seconds

@Composable
fun ReferralsScreen(
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    var loading by remember { mutableStateOf(false) }
    var showFirstAd by remember { mutableStateOf(false) }
    var showSecondAd by remember { mutableStateOf(false) }
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val user by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())
    val context = LocalContext.current
    val clipboardManager: ClipboardManager = LocalClipboardManager.current
    val appPackageName = context.applicationInfo.packageName
    val shareBodyText = "https://play.google.com/store/apps/details?id=$appPackageName"
    var referralId by remember { mutableStateOf("") }

    // Load referral ID
    LaunchedEffect(user) {
        if (user.isNotEmpty()) {
            referralId = user[0].referralID.uppercase(Locale.ROOT)
        }
    }

    // Share intent
    val sendIntent: Intent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(
            Intent.EXTRA_TEXT,
            "Earn with this awesome app. Use my referral code $referralId $shareBodyText"
        )
        type = "text/plain"
    }
    val shareIntent = Intent.createChooser(sendIntent, null)

    // Trigger second ad on screen entry (example)
    LaunchedEffect(Unit) {
        delay(2.seconds) // Delay to avoid immediate ad display
        showSecondAd = true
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
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ScreensHeader(headerName = "Referrals")
        BannerAd()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Earn Ksh 30 for each survey your referral completes. Below is your referral code",
                modifier = Modifier.padding(vertical = 16.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Referral code section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .shadow(4.dp, RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surface),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = referralId,
                    modifier = Modifier
                        .weight(7f)
                        .padding(16.dp),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "COPY",
                    modifier = Modifier
                        .weight(3f)
                        .clip(RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp))
                        .background(MaterialTheme.colorScheme.primary)
                        .clickable {
                            if (referralId.isNotEmpty()) {
                                clipboardManager.setText(AnnotatedString(referralId))
                                Toast.makeText(context, "Referral code copied!", Toast.LENGTH_SHORT).show()
                                showFirstAd = true // Trigger first ad after copying
                            } else {
                                Toast.makeText(context, "No referral code available", Toast.LENGTH_SHORT).show()
                            }
                        }
                        .padding(16.dp),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }

            // Share via section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Divider(
                    modifier = Modifier.weight(3f),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Share Via",
                    modifier = Modifier.weight(3f),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.primary
                )
                Divider(
                    modifier = Modifier.weight(3f),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Social media icons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SocialMediaIconHolder(icon = R.drawable.whatsapp, context, shareIntent)
                SocialMediaIconHolder(icon = R.drawable.twitter, context, shareIntent)
                SocialMediaIconHolder(icon = R.drawable.facebook, context, shareIntent)
            }

            // Refer friends button
            Button(
                onClick = {
                    if (referralId.isNotEmpty()) {
                        context.startActivity(shareIntent)
                        showSecondAd = true // Trigger second ad after sharing
                    } else {
                        Toast.makeText(context, "No referral code available", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = "Refer Friends",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Verification note
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(4.dp, RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "To prevent system abuse, we take time to verify and validate referrals. " +
                            "This may cause a delay in referral earnings being reflected in your account.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            NativeAdView()
        }
    }
}