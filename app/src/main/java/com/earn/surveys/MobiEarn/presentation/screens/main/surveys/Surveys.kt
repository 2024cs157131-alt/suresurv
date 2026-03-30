package com.earn.surveys.MobiEarn.presentation.screens.main.surveys

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.presentation.composables.components.dialogs.PremiumAlertDialog
import com.earn.surveys.MobiEarn.presentation.composables.components.dialogs.SurveyAlertDialog
import com.earn.surveys.MobiEarn.presentation.composables.components.survey.SurveyCardComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.survey.SurveysTopCard
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.GetSurveysViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel

@Composable
fun Surveys(
    navController: NavController,
    getSurveysViewModel: GetSurveysViewModel = hiltViewModel(),
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val state by getSurveysViewModel.state.collectAsState()
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val user by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())
    Box(
        modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .background(color = MaterialTheme.colorScheme.surfaceVariant)
                .padding(top = 0.dp, start = 10.dp, end = 10.dp, bottom = 81.dp)
        ) {
            state.data?.let { surveys ->
                val surveysNewTakenIds = mutableListOf<String>()
                if (user.isNotEmpty()) {
                    user[0].let {
                        for (survey in it.surveys) {
                            surveysNewTakenIds.add(survey.surveyID)
                        }
                        val surveyMutableList = surveys.surveys.toMutableList()
                        val filteredList = surveyMutableList.filter { survey ->
                            survey.surveyId !in surveysNewTakenIds
                        }
                        LazyColumn {
                            item() {
                                Column(
                                    modifier = Modifier
                                    .padding(top = 10.dp, start = 0.dp, end = 0.dp, bottom = 0.dp)
                                ) {
                                    SurveysTopCard()
                                }
                            }
                            item {
                                Text(
                                    text = surveys.surveyTag,
                                    modifier = Modifier.padding(top = 30.dp),
                                    style = MaterialTheme.typography.titleMedium,
                                )
                            }
                            items(count = filteredList.size, key = { item->
                                filteredList[item].surveyId
                            }) { surveyItem ->
                                SurveyCardComponent(navController, filteredList[surveyItem])
                            }
                        }
                        SurveyAlertDialog(navController = navController)
                        PremiumAlertDialog(navController = navController)
                    }
                }

            }
        }

        if (state.message.isNotEmpty()) {
            Text(text = state.message)
        }
        if (state.isLoading) {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
