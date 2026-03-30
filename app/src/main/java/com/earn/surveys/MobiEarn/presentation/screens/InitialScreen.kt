package com.earn.surveys.MobiEarn.presentation.screens

import android.annotation.SuppressLint
import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.composables.components.ProgressIndicatorCard
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.GetPlansAndPaymentDetailsViewModel
import com.earn.surveys.MobiEarn.utils.CheckInternetConnections
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@SuppressLint("UnrememberedMutableState")
@Composable
fun StartScreen(
    navController: NavController,
    dataStoreViewModel: DataStoreViewModel = hiltViewModel(),
    getPlansAndPaymentDetailsViewModel: GetPlansAndPaymentDetailsViewModel = hiltViewModel()
) {
    val checkInternetConnections = CheckInternetConnections()
    val context = LocalContext.current
    val userIsRegistered by dataStoreViewModel.getUserIsRegistered().collectAsState(initial = false)
    val userIsLoggedOut by dataStoreViewModel.getUserLoggedOut().collectAsState(initial = false)
    val state by getPlansAndPaymentDetailsViewModel.state.collectAsState()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        if (checkInternetConnections.isNetworkConnected(context)) {
                state.data?.let {
                    ProgressIndicatorCard()
                    LaunchedEffect(Unit){
                        delay(0.5.seconds)
                        if (userIsRegistered && userIsLoggedOut) {
                            navController.navigate(NavigationRoutes.Login.navigationRoute)
                        }
                        if (userIsRegistered && !userIsLoggedOut) {
                            navController.navigate(NavigationRoutes.Main.navigationRoute)
                        }
                        if (!userIsRegistered){
                            navController.navigate(NavigationRoutes.SlideScreen.navigationRoute)
                        }
                    }
                }
            if (state.isLoading){
                ProgressIndicatorCard()
            }
            if (state.message.isNotEmpty()){
                Text(
                    text = state.message,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    color = MaterialTheme.colorScheme.surface,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center
                )
            }
        }else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 50.dp, end = 50.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.no_wifi),
                    contentDescription = "No internet connection",
                    modifier = Modifier
                        .height(60.dp)
                        .width(60.dp)
                )
                Text(
                    text = "Make sure your device has an active internet connection\n" + "Then click RESTART APP",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    color = MaterialTheme.colorScheme.surface,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center
                )

                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(50.dp),
                    onClick = {
                        val packageManager: PackageManager = context.packageManager
                        val intent: Intent = packageManager.getLaunchIntentForPackage(context.packageName)!!
                        val componentName: ComponentName = intent.component!!
                        val restartIntent: Intent =
                            Intent.makeRestartActivityTask(componentName)
                        context.startActivity(restartIntent)
                        Runtime.getRuntime().exit(0)
                    },
                    border = BorderStroke(
                        width = 2.dp,
                        color = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Text(text = "RESTART APP", color = MaterialTheme.colorScheme.surface)
                }
            }
        }
    }
}