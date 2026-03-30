package com.earn.surveys.MobiEarn.presentation.composables.components.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes

@Composable
fun AuthButtonsHolder(
    navController: NavController
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = {
                      navController.navigate(NavigationRoutes.Login.navigationRoute)
            },
            modifier = Modifier.padding(start = 0.dp, end = 5.dp, top = 0.dp, bottom = 0.dp).weight(1F),
        ) {
            Text(text = "Login",modifier = Modifier.padding(3.dp), color = MaterialTheme.colorScheme.surface)
        }
        Button(
            onClick = {
                      navController.navigate(NavigationRoutes.Register.navigationRoute)
            },
            modifier = Modifier.padding(start = 5.dp, end = 0.dp, top = 0.dp, bottom = 0.dp).weight(1F),
        ) {
            Text(text = "Register",modifier = Modifier.padding(3.dp), color = MaterialTheme.colorScheme.surface)
        }
    }
}