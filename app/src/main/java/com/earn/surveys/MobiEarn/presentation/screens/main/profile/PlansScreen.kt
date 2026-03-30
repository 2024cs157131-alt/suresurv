package com.earn.surveys.MobiEarn.presentation.screens.main.profile

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.presentation.ads.BannerAd
import com.earn.surveys.MobiEarn.presentation.composables.components.GeneralHeader
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.GetPlansAndPaymentDetailsViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel

@Composable
fun PlansScreen(
    navController: NavController,
    getPlansAndPaymentDetailsViewModel: GetPlansAndPaymentDetailsViewModel = hiltViewModel(),
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val user by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())
    val context = LocalContext.current
    val state by getPlansAndPaymentDetailsViewModel.state.collectAsState()
    val selectedPlan = remember {
        mutableIntStateOf(0)
    }
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            state.data?.let {
                if (user.isNotEmpty()) {
                    when (user[0].accountPlan) {
                        0 -> {
                            selectedPlan.intValue = 0
                        }

                        1 -> {
                            selectedPlan.intValue = 1
                        }

                        2 -> {
                            selectedPlan.intValue = 2
                        }

                        3 -> {
                            selectedPlan.intValue = 3
                        }
                    }
                    val plans = it.surveyPlans
                    Column(
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(0.7F)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            GeneralHeader(navController = navController, title = "Upgrade Account")
                        }
                        BannerAd()
                        Column(
                            Modifier
                                .weight(8.6F)
                                .fillMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(
                                        topStart = 15.dp,
                                        topEnd = 15.dp
                                    )
                                )
                                .padding(start = 10.dp, end = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            LazyColumn {
                                items(count = plans.size) { plan ->
                                    Column(
                                        modifier = Modifier.padding(top = 5.dp, bottom = 5.dp)
                                    ) {
                                        PlanCard(
                                            plan = plans[plan],
                                            selectedPlanIndex = selectedPlan.intValue,
                                            planIndex = plan,
                                            onPlanSelected = {
                                                selectedPlan.intValue = plan
                                            },
                                            currentAccountPlan = user[0].accountPlan
                                        )
                                    }

                                }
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
                            Button(
                                onClick = {
                                    if (selectedPlan.intValue != user[0].accountPlan) {
                                        dataStoreViewModel.savePlanIndex(selectedPlan.intValue)
                                        navController.navigate(NavigationRoutes.PaymentsScreen.navigationRoute)
                                    } else {
                                        Toast.makeText(
                                            context,
                                            "Please select a plan package you are not subscribed to to upgrade",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Proceed to upgrade",
                                    color = MaterialTheme.colorScheme.surface,
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }
                    }
                }
            }
            if (state.message.isNotEmpty()) {
                Text(text = state.message)
            }
            if (state.isLoading) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }



}