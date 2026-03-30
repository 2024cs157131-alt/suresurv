package com.earn.surveys.MobiEarn.presentation.screens.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.earn.surveys.MobiEarn.presentation.screens.StartScreen
import com.earn.surveys.MobiEarn.presentation.screens.auth.AuthWelcomeScreen
import com.earn.surveys.MobiEarn.presentation.screens.auth.LoginScreen
import com.earn.surveys.MobiEarn.presentation.screens.auth.ReferralCodeScreen
import com.earn.surveys.MobiEarn.presentation.screens.auth.RegisterScreen
import com.earn.surveys.MobiEarn.presentation.screens.main.MainHolder
import com.earn.surveys.MobiEarn.presentation.screens.welcomeSlides.SlideScreen

@Composable
fun NavigationSetUp(
    navHostController: NavHostController
) {
    NavHost(
        navController = navHostController,
        startDestination = NavigationRoutes.StartScreen.navigationRoute
    ) {
        composable(route = NavigationRoutes.StartScreen.navigationRoute) {
            StartScreen(navController = navHostController)
        }

        composable(route = NavigationRoutes.SlideScreen.navigationRoute) {
            SlideScreen(navController = navHostController)
        }
        composable(route = NavigationRoutes.Auth.navigationRoute) {
            AuthWelcomeScreen(navController = navHostController)
        }
        composable(route = NavigationRoutes.Login.navigationRoute) {
            LoginScreen(navController = navHostController)
        }
        composable(route = NavigationRoutes.Register.navigationRoute) {
            RegisterScreen(navController = navHostController)
        }
        composable(route = NavigationRoutes.Referral.navigationRoute) {
            ReferralCodeScreen(navController = navHostController)
        }
        composable(route = NavigationRoutes.Main.navigationRoute) {
            MainHolder()
        }
    }
}