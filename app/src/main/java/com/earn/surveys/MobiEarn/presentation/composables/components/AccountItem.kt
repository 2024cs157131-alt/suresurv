package com.earn.surveys.MobiEarn.presentation.composables.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.utils.Constants

@Composable
fun AccountItem(
    navController: NavController,
    route: String,
    icon: Int,
    text: String,
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()

    ) {
    val uriHandler = LocalUriHandler.current
    val uri = Constants.PRIVACY_POLICY_URI
    Row(
        modifier = Modifier
            .clickable(
                onClick = {
                    if (text == "Privacy Policy"){
                        uriHandler.openUri(uri)
                    }
                    if (text == "Logout") {
                        dataStoreViewModel.saveShowLoggedOutDialog(true)
                    }else{
                        navController.navigate(route)
                    }
                }
            )
            .fillMaxWidth()
            .padding(5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(40.dp)
                    .border(
                        width = 1.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(30.dp)
                    )
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(30.dp)
                    )
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(icon), contentDescription = "",
                        modifier = Modifier.height(25.dp)
                    )
                }
            }
            Text(text = text, modifier = Modifier.padding(start = 20.dp),
                style = MaterialTheme.typography.titleMedium)
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.ArrowForward,
                modifier = Modifier
                    .width(25.dp)
                    .height(25.dp),
                contentDescription = text
            )
        }
    }
}