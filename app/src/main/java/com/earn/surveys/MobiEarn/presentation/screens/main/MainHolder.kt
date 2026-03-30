package com.earn.surveys.MobiEarn.presentation.screens.main

import android.annotation.SuppressLint
import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.earn.surveys.MobiEarn.presentation.screens.main.navigation.BottomNavigationBar
import com.earn.surveys.MobiEarn.presentation.screens.main.navigation.NavigationSetup
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainHolder(
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val userLoggedOut by dataStoreViewModel.getUserLoggedOut().collectAsState(initial = false)

    var showExitDialog by rememberSaveable { mutableStateOf(false) }

    // Ad loading and lifecycle are now handled inside the NativeAdView composable.
    // We no longer need these variables or the LaunchedEffect/DisposableEffect blocks here.

    if (userLoggedOut) {
        val packageManager: PackageManager = context.packageManager
        val intent: Intent = packageManager.getLaunchIntentForPackage(context.packageName)!!
        val componentName: ComponentName = intent.component!!
        val restartIntent: Intent = Intent.makeRestartActivityTask(componentName)
        context.startActivity(restartIntent)
        Runtime.getRuntime().exit(0)
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    var showBottomBar by rememberSaveable { mutableStateOf(true) }

    showBottomBar = when (navBackStackEntry?.destination?.route) {
        NavigationRoutes.Payments.navigationRoute -> false
        NavigationRoutes.Plans.navigationRoute -> false
        NavigationRoutes.Withdraw.navigationRoute -> false
        NavigationRoutes.Loyalties.navigationRoute -> false
        NavigationRoutes.StartSurvey.navigationRoute -> false
        NavigationRoutes.SurveyFinal.navigationRoute -> false
        NavigationRoutes.PaymentsScreen.navigationRoute -> false
        else -> true
    }

    BackHandler(enabled = navBackStackEntry?.destination?.route == NavigationRoutes.Home.navigationRoute) {
        showExitDialog = true
    }

    if (showExitDialog) {
        // The call to ExitDialogWithAd no longer needs ad-related parameters.
        ExitDialogWithAd(
            onDismissRequest = { showExitDialog = false },
            onConfirmExit = { (context as? android.app.Activity)?.finish() }
        )
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    BottomNavigationBar(navController = navController)
                }
            }
        ) {
            NavigationSetup(navHostController = navController)
        }
    }
}
