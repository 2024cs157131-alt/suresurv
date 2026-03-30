package com.earn.surveys.MobiEarn.presentation.screens.main.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.ads.BannerAd
import com.earn.surveys.MobiEarn.presentation.ads.NativeAdView
import com.earn.surveys.MobiEarn.presentation.composables.components.AccountItem
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.ScreensHeader
import com.earn.surveys.MobiEarn.presentation.composables.components.UserDetailsComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.dialogs.LogOutDialog
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes

@Composable
fun ProfileScreen(
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = MaterialTheme.colorScheme.primary)
    ) {
        ScreensHeader(headerName = "Profile")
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
                .padding(start = 10.dp, end = 10.dp, bottom = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            UserDetailsComponent(navController)
            DividerComponent(thickness = 30.dp, color = MaterialTheme.colorScheme.surfaceVariant)
            DividerComponent(thickness = 1.dp, color = Color.Black)
            DividerComponent(thickness = 30.dp, color = MaterialTheme.colorScheme.surfaceVariant)
            AccountItem(navController, NavigationRoutes.Plans.navigationRoute, icon = R.drawable.membership , text = "Upgrade Account" )
            AccountItem(navController, NavigationRoutes.Plans.navigationRoute, icon = R.drawable.privacy , text = "Privacy Policy" )
            AccountItem(navController ,NavigationRoutes.Plans.navigationRoute,icon = R.drawable.logout , text = "Logout" )
            LogOutDialog()

        }
        NativeAdView()
    }

}