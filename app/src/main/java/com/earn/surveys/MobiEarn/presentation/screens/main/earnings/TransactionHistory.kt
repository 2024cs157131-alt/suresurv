package com.earn.surveys.MobiEarn.presentation.screens.main.earnings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.domain.models.user.SurveyTaken
import com.earn.surveys.MobiEarn.presentation.composables.components.ProgressIndicatorCard
import com.earn.surveys.MobiEarn.presentation.composables.components.TransactionItem
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun TransactionHistory(
    navController: NavController,
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val user by roomDatabaseViewModel.getUser(email).collectAsState(initial = null)
    val showSurveys = rememberSaveable {
        mutableStateOf(false)
    }
    val surveysTaken = rememberSaveable {
        mutableListOf<SurveyTaken>()
    }
    LaunchedEffect(Unit) {
        delay(1.seconds)
        surveysTaken.clear()
        user?.let { users ->
            val surveys = users[0].surveys
            for (surveyItem in surveys) {
                if (surveyItem.surveyAmount > 0) {
                    surveysTaken.add(surveyItem)
                }
            }
        }
        showSurveys.value = true
    }
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (showSurveys.value) {
            if (surveysTaken.size > 0) {
                repeat(times = surveysTaken.size) {
                    TransactionItem(surveysTaken[it])
                }
            } else {
                Text(text = "No Survey Completed Yet", Modifier.padding(10.dp))
            }
        } else {
            ProgressIndicatorCard()
        }
    }
}