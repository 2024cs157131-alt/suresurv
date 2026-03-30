package com.earn.surveys.MobiEarn.presentation.composables.components.survey

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.domain.models.Survey
import com.earn.surveys.MobiEarn.presentation.ads.NativeAdView
import com.earn.surveys.MobiEarn.presentation.composables.components.BackArrowComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent

@Composable
fun StartSurveyComponent(
    navController: NavController,
    survey: Survey,
    onStartSurvey: () -> Unit
) {
    val appName = stringResource(id = R.string.app_name)
    Column(
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.primary)
            .fillMaxSize()
            .padding(13.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            BackArrowComponent(navController)
            Text(
                text = "Ksh "+survey.surveyAmount,
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.onPrimary,
                        shape = RoundedCornerShape(50.dp)
                    )
                    .padding(10.dp),
                color = MaterialTheme.colorScheme.surface
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
        ) {
            DividerComponent(thickness = 50.dp, color = MaterialTheme.colorScheme.primary)
            StartSurveyHeader(surveyCategory = survey.surveyCategory, surveyAmount = survey.surveyAmount)
            DividerComponent(thickness = 15.dp, color = MaterialTheme.colorScheme.primary)
            Column(
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(
                            20.dp
                        )
                    )
                    .fillMaxWidth()
                    .padding(13.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                DividerComponent(thickness = 10.dp, color = MaterialTheme.colorScheme.surface)
                Text(
                    text = "You are about to take $appName survey. You were pre-qualified for this survey and will earn Ksh ${survey.surveyAmount}",
                    style = MaterialTheme.typography.titleMedium
                )
                DividerComponent(thickness = 15.dp, color = MaterialTheme.colorScheme.surface)
                StartSurveySubText(
                    icon = R.drawable.feather,
                    text = "We look for authentic, open and honest feedback"
                )
                StartSurveySubText(icon = R.drawable.confetti, text = "Earn money and have fun")
                Button(
                    onClick = onStartSurvey,
                    modifier = Modifier.fillMaxWidth(),
                    content = {
                        Text(
                            text = "Continue to Survey",
                            modifier = Modifier.padding(3.dp),
                            color = MaterialTheme.colorScheme.surface
                        )
                    }
                )

            }
            Column(
                modifier = Modifier.padding(top = 50.dp)
            ) {
                NativeAdView()
            }
        }


    }
}