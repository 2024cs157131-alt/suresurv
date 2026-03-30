package com.earn.surveys.MobiEarn.presentation.screens.main.earnings

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.ads.InterstitialAdManager
import com.earn.surveys.MobiEarn.presentation.ads.NativeAdView
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.GeneralHeader
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun Withdraw(
    navController: NavController,
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    var loading by remember { mutableStateOf(false) }
    var showFirstAd by remember { mutableStateOf(false) }
    var showSecondAd by remember { mutableStateOf(false) }
    var balanceInput by remember { mutableStateOf("") }
    var accountBalanceError by remember { mutableStateOf<String?>(null) }
    var balanceInputError by remember { mutableStateOf<String?>(null) }
    var processingWithdrawal by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val user by roomDatabaseViewModel.getUser(email).collectAsState(initial = null)
    var accountBalance by remember { mutableStateOf(0) }

    // Calculate account balance
    LaunchedEffect(user) {
        user?.let { users ->
            accountBalance = if (users.isNotEmpty()) {
                users[0].surveys.sumOf { it.surveyAmount }
            } else {
                0 // Default to 0 if no user data is available
            }
        }
    }

    // Validation logic
    fun validateFields(): Boolean {
        accountBalanceError = when {
            accountBalance < 4500 -> "Account balance below minimum withdrawal limit (Ksh 4500)"
            else -> null
        }

        balanceInputError = when {
            balanceInput.isEmpty() -> "Please enter an amount"
            balanceInput.toIntOrNull() == null -> "Invalid amount"
            balanceInput.toInt() <= 0 -> "Amount must be greater than 0"
            balanceInput.toInt() > accountBalance -> "Amount exceeds available balance"
            else -> null
        }

        return accountBalanceError == null && balanceInputError == null
    }

    // Process withdrawal and trigger first ad
    if (processingWithdrawal) {
        LaunchedEffect(Unit) {
            try {
                delay(2.seconds) // Simulate withdrawal processing
                // Add logic to process withdrawal (e.g., update database, call API)
                // For example: roomDatabaseViewModel.updateBalance(email, accountBalance - balanceInput.toInt())
                processingWithdrawal = false
                showFirstAd = true // Trigger first ad after successful withdrawal
                Toast.makeText(context, "Withdrawal request submitted!", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                processingWithdrawal = false
                Toast.makeText(context, "Withdrawal failed: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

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
        GeneralHeader(navController = navController, title = "Withdraw")

        // Native ad and withdrawal form
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NativeAdView()

            Image(
                painter = painterResource(id = R.drawable.mpesa),
                contentDescription = "M-PESA Icon",
                modifier = Modifier
                    .height(70.dp)
                    .padding(bottom = 8.dp)
            )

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
                    text = "Available Account Balance",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Ksh $accountBalance",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                DividerComponent(
                    thickness = 16.dp,
                    color = MaterialTheme.colorScheme.surface
                )
                OutlinedTextField(
                    value = balanceInput,
                    onValueChange = { balanceInput = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(4.dp, RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surface),
                    label = { Text("Amount to Withdraw") },
                    placeholder = { Text("e.g. 5000", style = MaterialTheme.typography.bodyMedium) },
                    leadingIcon = {
                        Image(
                            painter = painterResource(id = R.drawable.dollar),
                            contentDescription = "Amount Icon",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    supportingText = {
                        balanceInputError?.let {
                            Text(
                                text = it,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall,
                                fontSize = 12.sp
                            )
                        } ?: accountBalanceError?.let {
                            Text(
                                text = it,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall,
                                fontSize = 12.sp
                            )
                        }
                    },
                    isError = balanceInputError != null || accountBalanceError != null
                )
            }
        }

        // Withdraw button
        Button(
            onClick = {
                if (validateFields()) {
                    processingWithdrawal = true
                } else {
                    Toast.makeText(context, "Please fix the errors", Toast.LENGTH_SHORT).show()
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
                text = "Withdraw",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        // Progress indicator
        AnimatedVisibility(
            visible = processingWithdrawal,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Processing Withdrawal...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                // Reuse ProgressIndicatorCard if desired
                // ProgressIndicatorCard()
            }
        }
    }
}