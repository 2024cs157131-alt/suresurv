package com.earn.surveys.MobiEarn.presentation.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.auth.AuthButtonsHolder
import com.earn.surveys.MobiEarn.presentation.composables.components.auth.AuthHeader
import com.earn.surveys.MobiEarn.presentation.composables.components.auth.AuthScreenImageHolder

@Composable
fun AuthWelcomeScreen(
    navController: NavController,
) {
    val appName = stringResource(id = R.string.app_name)
    Column(
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.primary)
            .fillMaxSize()
            .padding(13.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                AuthScreenImageHolder(image = R.drawable.icon, imagePadding = 10.dp)
            }
            DividerComponent(thickness = 10.dp, color = MaterialTheme.colorScheme.primary)
            Column(
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(
                            20.dp
                        )
                    )
                    .fillMaxWidth()
                    .padding(13.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                AuthHeader(
                    bigHeader = appName,
                    smallHeader = "Click on register to create a new account or login if you have an account"
                )
                DividerComponent(thickness = 15.dp, color = MaterialTheme.colorScheme.surface)
                AuthButtonsHolder(navController)
                DividerComponent(thickness = 15.dp, color = MaterialTheme.colorScheme.surface)
//                TextLinkHolder(text = "Our Terms and Conditions")
//                DividerComponent(thickness = 15.dp, color = MaterialTheme.colorScheme.surface)
//                TextLinkHolder(text = "Our Privacy Policy")
            }
        }
    }
}