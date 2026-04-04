package com.earn.surveys.MobiEarn.presentation.screens.main.profile

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.presentation.ads.BannerAd
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.GeneralHeader
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.GetPlansAndPaymentDetailsViewModel

@Composable
fun PaymentDetailsScreen(
    navController: NavController,
    getPlansAndPaymentDetailsViewModel: GetPlansAndPaymentDetailsViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val planIndex by dataStoreViewModel.getPlanIndex().collectAsState(initial = 1)
    val state by getPlansAndPaymentDetailsViewModel.state.collectAsState()
    val showLeaveWarning = remember { mutableStateOf(false) }

    // Intercept hardware back button
    BackHandler {
        showLeaveWarning.value = true
    }

    // Warning dialog shown when user tries to leave before paying
    if (showLeaveWarning.value) {
        AlertDialog(
            onDismissRequest = { showLeaveWarning.value = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text(
                    text = "Payment Required",
                    style = MaterialTheme.typography.titleMedium
                )
            },
            text = {
                Text(
                    text = "You have not completed payment yet. Please pay via M-PESA and validate your payment to subscribe to this plan.",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(onClick = { showLeaveWarning.value = false }) {
                    Text(
                        text = "Stay & Pay",
                        color = MaterialTheme.colorScheme.surface
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showLeaveWarning.value = false
                    navController.popBackStack()
                }) {
                    Text(text = "Go Back")
                }
            }
        )
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            state.data?.let {
                val plans = it.surveyPlans
                val selectedPlan = plans[planIndex]
                Column(
                    modifier = Modifier
                        .weight(0.7F)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    GeneralHeader(
                        navController = navController,
                        title = "Payment Details",
                        onBackPressed = { showLeaveWarning.value = true }
                    )
                }
                BannerAd()
                LazyColumn(
                    Modifier
                        .weight(8.6F)
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp)
                        )
                        .padding(start = 10.dp, end = 10.dp, top = 4.dp, bottom = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Top
                ) {
                    item {
                        PlanPaymentDetails(selectedPlan)
                        DividerComponent(
                            thickness = 15.dp,
                            color = MaterialTheme.colorScheme.surfaceVariant
                        )
                        HowToPay(selectedPlan, tillNumber = it.mpesaPaymentDetails.tillNumber)
                    }
                }
                Column(
                    modifier = Modifier
                        .weight(0.7F)
                        .fillMaxWidth()
                        .padding(2.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ValidatePaymentsDialog(
                        selectedPlan,
                        planIndex,
                        tillName = it.mpesaPaymentDetails.tillName,
                        navController
                    )
                }
            }
        }
        if (state.message.isNotEmpty()) {
            Text(text = state.message)
        }
        if (state.isLoading) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }
    }
}
