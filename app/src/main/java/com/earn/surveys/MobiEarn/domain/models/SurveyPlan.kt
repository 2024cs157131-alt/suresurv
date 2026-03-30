package com.earn.surveys.MobiEarn.domain.models


import com.squareup.moshi.Json

data class SurveyPlan(
    @Json(name = "dailyIncome")
    val dailyIncome: Int,
    @Json(name = "dailySurvey")
    val dailySurvey: Int,
    @Json(name = "earningPerSurvey")
    val earningPerSurvey: String,
    @Json(name = "minimumWithdrawal")
    val minimumWithdrawal: Int,
    @Json(name = "monthlyIncome")
    val monthlyIncome: Int,
    @Json(name = "planName")
    val planName: String,
    @Json(name = "price")
    val price: String
)