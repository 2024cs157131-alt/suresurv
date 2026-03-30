package com.earn.surveys.MobiEarn.presentation.screens.main.surveys

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.domain.models.Survey
import com.earn.surveys.MobiEarn.presentation.ads.BannerAd
import com.earn.surveys.MobiEarn.presentation.composables.components.survey.SurveyHeader
import com.earn.surveys.MobiEarn.presentation.composables.components.survey.SurveyQuestionCardComponent
import com.earn.surveys.MobiEarn.utils.Constants
import kotlinx.coroutines.delay

@Composable
fun SurveyComponent(
    survey: Survey,
    navController: NavController
) {
    var timeLeft by remember { mutableStateOf(Constants.TIMER_LIMIT) }
    LaunchedEffect(key1 = timeLeft) {
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
    }
    SurveyHeader(time = timeLeft, amount = survey.surveyAmount)
    BannerAd()
    Column(
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.surfaceVariant)
            .fillMaxSize()
            .padding(13.dp)
    ) {
        SurveyQuestionCardComponent(survey, resetTimer = {
            timeLeft = Constants.TIMER_LIMIT
        }, timeLeft,navController)
    }
}