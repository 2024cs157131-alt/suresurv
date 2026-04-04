package com.earn.surveys.MobiEarn.presentation.screens.auth

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.ProgressIndicatorCard
import com.earn.surveys.MobiEarn.presentation.composables.components.auth.AuthHeader
import com.earn.surveys.MobiEarn.presentation.composables.components.auth.AuthHelperMessage
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import java.util.Locale

@Composable
fun ReferralCodeScreen(
    navController: NavController,
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val currentUser by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())

    val referralCodeValue = remember { mutableStateOf("") }
    val referralCodeValueError = remember { mutableStateOf(false) }
    val processing = remember { mutableStateOf(false) }

    if (processing.value) {
        val referrerList by roomDatabaseViewModel
            .getUserByReferralCode(referralCodeValue.value.uppercase(Locale.ROOT))
            .collectAsState(initial = null)

        LaunchedEffect(referrerList) {
            if (referrerList == null) return@LaunchedEffect

            if (currentUser.isEmpty()) {
                processing.value = false
                navController.navigate(NavigationRoutes.Main.navigationRoute)
                return@LaunchedEffect
            }

            val user = currentUser[0]
            if (referrerList!!.isNotEmpty()) {
                val updatedUser = user.copy(
                    referredBy = referralCodeValue.value.uppercase(Locale.ROOT)
                )
                roomDatabaseViewModel.upsertUser(updatedUser)
                Toast.makeText(context, "Referral code accepted!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Referral code not found", Toast.LENGTH_SHORT).show()
            }

            processing.value = false
            navController.navigate(NavigationRoutes.Main.navigationRoute)
        }
    }

    fun validateAndSave() {
        if (referralCodeValue.value.length < 10) {
            referralCodeValueError.value = true
            return
        }
        referralCodeValueError.value = false
        processing.value = true
    }

    Box(contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.primary)
                .padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(10.dp)
                    )
                    .fillMaxWidth()
                    .padding(13.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                AuthHeader(
                    bigHeader = "Get 200 Loyalty Points",
                    smallHeader = "If you are invited by someone, please enter your invitation code to earn your first 10 credits"
                )
                OutlinedTextField(
                    value = referralCodeValue.value,
                    onValueChange = { referralCodeValue.value = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(text = "Referral Code") },
                    placeholder = {
                        Text(text = "Enter Referral Code", style = MaterialTheme.typography.bodyMedium)
                    },
                    leadingIcon = {
                        Image(
                            painter = painterResource(id = R.drawable.network),
                            contentDescription = "Text Field Icon",
                            modifier = Modifier.width(25.dp)
                        )
                    },
                    supportingText = {
                        if (referralCodeValueError.value) {
                            Text(
                                modifier = Modifier.fillMaxWidth(),
                                text = "Valid referral code required",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                )
                Button(
                    onClick = { validateAndSave() },
                    modifier = Modifier.fillMaxWidth(),
                    content = {
                        Text(text = "Save", modifier = Modifier.padding(3.dp), color = MaterialTheme.colorScheme.surface)
                    }
                )
                DividerComponent(thickness = 20.dp, color = MaterialTheme.colorScheme.surface)
                AuthHelperMessage(
                    firstMessage = "",
                    secondMessage = "I don't have invitation code",
                    navController,
                    authRoute = NavigationRoutes.Main.navigationRoute
                )
            }
        }
        if (processing.value) {
            ProgressIndicatorCard()
        }
    }
}
