package com.earn.surveys.MobiEarn.domain.models

data class Survey(
    val surveyAmount: Int,
    val surveyCategory: String,
    val surveyId: String,
    val surveyPaid: Boolean,
    val surveyQuestions: List<SurveyQuestion>
)