package com.earn.surveys.MobiEarn.presentation.screens.main.earnings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.presentation.ads.BannerAd
import com.earn.surveys.MobiEarn.presentation.composables.components.BarChartComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.ScreensHeader
import com.earn.surveys.MobiEarn.presentation.composables.components.TransactionButtons
import com.earn.surveys.MobiEarn.presentation.composables.components.survey.SurveysTopCard
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes

@Composable
fun EarningsScreen(
    navController: NavController
){

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = MaterialTheme.colorScheme.primary)
    ) {
        ScreensHeader(headerName = "Earnings")
        BannerAd()
        Column(
            Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(
                        topStart = 15.dp,
                        topEnd = 15.dp
                    )
                )
                .padding(start = 10.dp, end = 10.dp, bottom = 76.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            LazyColumn(){
                item{
                    DividerComponent(thickness = 10.dp, color = MaterialTheme.colorScheme.surfaceVariant)
                    SurveysTopCard()
                    DividerComponent(thickness = 10.dp, color = MaterialTheme.colorScheme.surfaceVariant)
                    TransactionButtons(navController)
                }
                item{
                    DividerComponent(thickness = 10.dp, color = MaterialTheme.colorScheme.surfaceVariant)
                    BarChartComponent()
//                    VicoCharts()
                }

                item{
                    DividerComponent(thickness = 20.dp, color = MaterialTheme.colorScheme.surfaceVariant)
                }

                item {
                    Column(modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(10.dp)
                        )) {
                        Text(text = "Payment Details", modifier = Modifier.padding(10.dp),
                            style = MaterialTheme.typography.titleMedium)
                        PaymentMethod()
                        Text(text = "+ Add Payments Details",
                            modifier = Modifier
                                .clickable(
                                    onClick = {
                                        navController.navigate(NavigationRoutes.Payments.navigationRoute)
                                    }
                                )
                                .padding(10.dp)
                                .fillMaxWidth(),
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center)
                    }
                }
                item{
                    DividerComponent(thickness = 20.dp, color = MaterialTheme.colorScheme.surfaceVariant)
                }
                item {
                    Column(modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(10.dp)
                        )) {
                        Text(
                            text = "Transaction History", modifier = Modifier.padding(10.dp),
                            style = MaterialTheme.typography.titleMedium
                        )
                        TransactionHistory(navController = navController)
                    }
                }
                item{
                    DividerComponent(thickness = 20.dp, color = MaterialTheme.colorScheme.surfaceVariant)
                }

            }
        }
    }
}