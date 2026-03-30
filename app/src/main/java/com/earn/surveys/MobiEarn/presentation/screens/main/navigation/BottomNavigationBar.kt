package com.earn.surveys.MobiEarn.presentation.screens.main.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavigationBar(
    navController : NavController
){
    val items = listOf(
        NavigationItems.Home,
        NavigationItems.Earnings,
        NavigationItems.Referrals,
        NavigationItems.Profile
    )
    NavigationBar() {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        items.forEach { item ->
            NavigationBarItem(
                icon = {
                    Image(
                        painter = painterResource(id = item.navigationIcon),
                        contentDescription = item.navigationLabel,
                        modifier = Modifier.width(25.dp).height(25.dp)
                    )
                },
                label = { Text(text = item.navigationLabel,
                    style = MaterialTheme.typography.titleSmall) },
                selected = currentRoute == item.navigationRoute,
                onClick = {
                    navController.navigate(item.navigationRoute) {
                        navController.graph.startDestinationRoute?.let { route ->
                            popUpTo(route) {
                                saveState = true
                            }
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}