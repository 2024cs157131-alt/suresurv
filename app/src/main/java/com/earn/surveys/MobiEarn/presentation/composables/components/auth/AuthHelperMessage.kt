package com.earn.surveys.MobiEarn.presentation.composables.components.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AuthHelperMessage(
    firstMessage: String,
    secondMessage: String,
    navController: NavController,
    authRoute: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(text = firstMessage, style = MaterialTheme.typography.titleSmall)
        Text(
            text = secondMessage,
            modifier = Modifier.padding(start = 10.dp).clickable {
                navController.navigate(authRoute)
            },
            style = MaterialTheme.typography.titleMedium
        )
    }

}