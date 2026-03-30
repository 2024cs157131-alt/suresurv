package com.earn.surveys.MobiEarn.presentation.screens.main.earnings

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.domain.models.user.PaymentDetails
import com.earn.surveys.MobiEarn.presentation.ads.InterstitialAdManager
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.GeneralHeader
import com.earn.surveys.MobiEarn.presentation.composables.components.ProgressIndicatorCard
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import kotlinx.coroutines.delay
import java.util.regex.Pattern
import kotlin.time.Duration.Companion.seconds

@Composable
fun AddPaymentDetails(
    navController: NavController,
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel()
) {
    var loading by remember { mutableStateOf(false) }
    var showFirstAd by remember { mutableStateOf(false) }
    var showSecondAd by remember { mutableStateOf(false) }
    var fullName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var fullNameError by remember { mutableStateOf<String?>(null) }
    var phoneNumberError by remember { mutableStateOf<String?>(null) }
    var savingData by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // Validation logic
    fun validateFields(): Boolean {
        fullNameError = when {
            fullName.isEmpty() -> "Name cannot be empty"
            fullName.length < 3 -> "Name must be at least 3 characters"
            else -> null
        }

        val phonePattern = "^[+]?[0-9]{10,13}$"
        phoneNumberError = when {
            phoneNumber.isEmpty() -> "Phone number cannot be empty"
            !Pattern.compile(phonePattern).matcher(phoneNumber).matches() -> "Invalid phone number format"
            else -> null
        }

        return fullNameError == null && phoneNumberError == null
    }

    // Save payment details and trigger first ad
    if (savingData) {
        LaunchedEffect(Unit) {
            try {
                val paymentDetails = PaymentDetails(
                    paymentAdded = true,
                    paymentMethod = "M-PESA",
                    name = fullName,
                    phone = phoneNumber
                )
                roomDatabaseViewModel.upsertPaymentDetails(paymentDetails)
                delay(2.seconds)
                savingData = false
                showFirstAd = true // Trigger first ad after saving
                Toast.makeText(context, "Payment added successfully", Toast.LENGTH_LONG).show()
                navController.navigate(NavigationRoutes.Earnings.navigationRoute)
            } catch (e: Exception) {
                savingData = false
                Toast.makeText(context, "Failed to save payment details: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    // Trigger second ad (example: after navigation or another event)
    LaunchedEffect(navController.currentBackStackEntry) {
        // Example: Trigger second ad when returning to Earnings screen
        if (navController.currentDestination?.route == NavigationRoutes.Earnings.navigationRoute) {
            delay(3.seconds) // Delay to avoid overlap with first ad
            showSecondAd = true
        }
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
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GeneralHeader(navController = navController, title = "Add Payment Details")

            // Input fields
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.mpesa),
                    contentDescription = "M-PESA Logo",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .padding(bottom = 16.dp)
                )

                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(4.dp, RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surface),
                    label = { Text("Enter M-PESA Name") },
                    placeholder = { Text("e.g. John Doe", style = MaterialTheme.typography.bodyMedium) },
                    leadingIcon = {
                        Image(
                            painter = painterResource(id = R.drawable.user),
                            contentDescription = "Name Icon",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    supportingText = {
                        fullNameError?.let {
                            Text(
                                text = it,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall,
                                fontSize = 12.sp
                            )
                        }
                    },
                    isError = fullNameError != null
                )

                DividerComponent(
                    thickness = 32.dp,
                    color = MaterialTheme.colorScheme.surfaceVariant
                )

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(4.dp, RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surface),
                    label = { Text("M-PESA Number") },
                    placeholder = { Text("e.g. +254712345678", style = MaterialTheme.typography.bodyMedium) },
                    leadingIcon = {
                        Image(
                            painter = painterResource(id = R.drawable.phone),
                            contentDescription = "Phone Icon",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    supportingText = {
                        phoneNumberError?.let {
                            Text(
                                text = it,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall,
                                fontSize = 12.sp
                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = phoneNumberError != null
                )
            }

            // Submit button
            Button(
                onClick = {
                    if (validateFields()) {
                        savingData = true
                    } else {
                        Toast.makeText(context, "Please fix the errors", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(56.dp)
                    .clip(RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = "Add Payment Details",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            // Progress indicator
            AnimatedVisibility(
                visible = savingData,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                ProgressIndicatorCard()
            }
        }
    }
}