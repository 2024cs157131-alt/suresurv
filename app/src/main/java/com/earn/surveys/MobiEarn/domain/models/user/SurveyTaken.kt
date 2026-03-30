package com.earn.surveys.MobiEarn.domain.models.user

data class SurveyTaken(
    val surveyAmount: Int,
    val dayOfWeek: String,
    val date: String,
    val surveyID: String
)
