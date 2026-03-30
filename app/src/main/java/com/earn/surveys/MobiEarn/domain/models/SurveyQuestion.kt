package com.earn.surveys.MobiEarn.domain.models

data class SurveyQuestion(
    val surveyAnswers: List<String>,
    val surveyQuestion: String,
    val surveyType: Int
)