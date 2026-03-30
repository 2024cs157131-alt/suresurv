package com.earn.surveys.MobiEarn.presentation.screens.main.navigation

import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes

sealed class NavigationItems(val navigationRoute: String, val navigationIcon: Int, val navigationLabel: String){
    data object Home: NavigationItems(NavigationRoutes.Home.navigationRoute, R.drawable.home, "Home")
    data object Earnings: NavigationItems(NavigationRoutes.Earnings.navigationRoute, R.drawable.income, "Earnings")
    data object Referrals: NavigationItems(NavigationRoutes.Referrals.navigationRoute, R.drawable.network, "Referrals")
    data object Profile: NavigationItems(NavigationRoutes.Profile.navigationRoute, R.drawable.user, "Profile")
}
