package com.earn.surveys.MobiEarn.presentation.screens.main.surveys

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.presentation.composables.components.survey.StartSurveyComponent
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.GetSurveysViewModel

@Composable
fun StartSurvey(
    navController: NavController,
    getSurveysViewModel: GetSurveysViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val state by getSurveysViewModel.state.collectAsState()
    val startSurvey = remember {
        mutableStateOf(false)
    }
    val surveyID by dataStoreViewModel.getSurveyId().collectAsState(initial = "")
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        state.data?.let { surveys ->
            val survey = surveys.surveys.filter {
                it.surveyId == surveyID
            }
            if (!startSurvey.value) {
                Column(modifier = Modifier.fillMaxSize()) {
                    StartSurveyComponent(navController = navController, survey[0], onStartSurvey = {
                        startSurvey.value = true
                    })
                }
            }
            if (startSurvey.value) {
                Column(modifier = Modifier.fillMaxSize()) {
                    SurveyComponent(survey[0], navController)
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