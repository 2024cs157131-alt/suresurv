package com.earn.surveys.MobiEarn.presentation.screens.main.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.earn.surveys.MobiEarn.presentation.screens.main.earnings.AddPaymentDetails
import com.earn.surveys.MobiEarn.presentation.screens.main.earnings.EarningsScreen
import com.earn.surveys.MobiEarn.presentation.screens.main.earnings.Loyalties
import com.earn.surveys.MobiEarn.presentation.screens.main.earnings.Withdraw
import com.earn.surveys.MobiEarn.presentation.screens.main.profile.PaymentDetailsScreen
import com.earn.surveys.MobiEarn.presentation.screens.main.profile.PlansScreen
import com.earn.surveys.MobiEarn.presentation.screens.main.profile.ProfileScreen
import com.earn.surveys.MobiEarn.presentation.screens.main.referrals.ReferralsScreen
import com.earn.surveys.MobiEarn.presentation.screens.main.surveys.Home
import com.earn.surveys.MobiEarn.presentation.screens.main.surveys.StartSurvey
import com.earn.surveys.MobiEarn.presentation.screens.main.surveys.SurveyFinalScreen
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes

@Composable
fun NavigationSetup(
    navHostController: NavHostController
){
    NavHost(navController = navHostController, startDestination = NavigationRoutes.Home.navigationRoute ){
        composable(route = NavigationRoutes.Home.navigationRoute){
            Home(navHostController)
        }
        composable(route = NavigationRoutes.Referrals.navigationRoute){
            ReferralsScreen()
        }
        composable(route = NavigationRoutes.Earnings.navigationRoute){
            EarningsScreen(navHostController)
        }
        composable(route = NavigationRoutes.Profile.navigationRoute){
            ProfileScreen(navHostController)
        }
        composable(route = NavigationRoutes.Plans.navigationRoute){
            PlansScreen(navHostController)
        }
        composable(route = NavigationRoutes.Payments.navigationRoute){
            AddPaymentDetails(navHostController)
        }
        composable(route = NavigationRoutes.Withdraw.navigationRoute){
            Withdraw(navHostController)
        }
        composable(route = NavigationRoutes.Loyalties.navigationRoute){
            Loyalties(navHostController)
        }
        composable(route = NavigationRoutes.StartSurvey.navigationRoute){
            StartSurvey(navHostController)
        }
        composable(route = NavigationRoutes.SurveyFinal.navigationRoute){
            SurveyFinalScreen(navHostController)
        }
        composable(route = NavigationRoutes.PaymentsScreen.navigationRoute){
            PaymentDetailsScreen(navController = navHostController)
        }
    }
}