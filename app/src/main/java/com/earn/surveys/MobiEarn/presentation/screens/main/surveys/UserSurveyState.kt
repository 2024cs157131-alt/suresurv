package com.earn.surveys.MobiEarn.presentation.screens.main.surveys

import com.earn.surveys.MobiEarn.domain.models.user.SurveyTaken

data class UserSurveyState(
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val phoneNumber: Int = 0,
    val accountPlan: Int = 0,
    val referralID: String = "",
    var surveys: List<SurveyTaken> = emptyList()
)
