package com.earn.surveys.MobiEarn.presentation.screens.navigation

sealed class NavigationRoutes(val navigationRoute: String) {
    data object StartScreen : NavigationRoutes("start_screen_route")
    data object HowToEarnScreen : NavigationRoutes("how_to_earn_screen_route")
    data object SlideScreen : NavigationRoutes("slide_route")
    data object Auth : NavigationRoutes("auth_route")
    data object Login : NavigationRoutes("login_route")
    data object Register : NavigationRoutes("register_route")
    data object Referral : NavigationRoutes("referral_route")
    data object Main : NavigationRoutes("main-holder")
    data object Home : NavigationRoutes("home_route")
    data object Referrals : NavigationRoutes("referrals_route")
    data object Earnings : NavigationRoutes("earnings_route")
    data object Profile : NavigationRoutes("profile_route")
    data object Plans : NavigationRoutes("plans_route")
    data object Payments : NavigationRoutes("payments_route")
    data object Withdraw : NavigationRoutes("withdraw_route")
    data object Loyalties : NavigationRoutes("loyalties_route")
    data object StartSurvey : NavigationRoutes("start_survey_route")
    data object SurveyFinal : NavigationRoutes("survey_final_route")
    data object PaymentsScreen : NavigationRoutes("payments_details_screen")
}
