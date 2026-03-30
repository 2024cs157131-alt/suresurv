package com.earn.surveys.MobiEarn.presentation.composables.components.survey

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun StartSurveyHeader(
    surveyCategory: String,
    surveyAmount: Int
) {
    Column() {
        Text(text = surveyCategory, color = MaterialTheme.colorScheme.surface)
        Text(
            text = "You will earn Ksh $surveyAmount",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.surface
        )
    }
}