package com.earn.surveys.MobiEarn.domain.models


import com.squareup.moshi.Json

data class Plan(
    @Json(name = "moneyMaking")
    val moneyMaking: List<MoneyMaking>,
    @Json(name = "mpesaPaymentDetails")
    val mpesaPaymentDetails: MpesaPaymentDetails,
    @Json(name = "surveyPlans")
    val surveyPlans: List<SurveyPlan>,
    @Json(name = "visibility")
    val visibility: Boolean
)