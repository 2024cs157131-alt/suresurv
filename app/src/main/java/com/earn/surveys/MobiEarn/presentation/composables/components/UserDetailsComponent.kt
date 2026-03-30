package com.earn.surveys.MobiEarn.presentation.composables.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.Text
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.GetPlansAndPaymentDetailsViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun UserDetailsComponent(
    navController: NavController,
    getPlansAndPaymentDetailsViewModel: GetPlansAndPaymentDetailsViewModel = hiltViewModel(),
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val state by getPlansAndPaymentDetailsViewModel.state.collectAsState()
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val usersList by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())
    val name = remember {
        mutableStateOf("")
    }
    val accountType = remember {
        mutableIntStateOf(0)
    }
    LaunchedEffect(Unit) {
        delay(2.seconds)
            usersList.let { users ->
                name.value = users[0].fullName
                accountType.intValue = users[0].accountPlan
            }
    }
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            state.data?.let {
                val plans = it.surveyPlans
                Image(
                    painter = painterResource(R.drawable.user), contentDescription = "User",
                    modifier = Modifier.width(50.dp)
                )
                Text(text = name.value, style = MaterialTheme.typography.titleLarge)
                Text(text = email)

                Button(onClick = { }) {
                    Text(
                        text =
                        when (accountType.intValue) {
                            1 -> plans[1].planName
                            2 -> plans[2].planName
                            3 -> plans[3].planName
                            else -> plans[0].planName
                        }, color = MaterialTheme.colorScheme.surface
                    )
                }
            }
        }
        if (state.message.isNotEmpty()) {
            androidx.compose.material3.Text(text = state.message)
        }
        if (state.isLoading) {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}