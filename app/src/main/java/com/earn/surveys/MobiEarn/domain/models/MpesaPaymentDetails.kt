package com.earn.surveys.MobiEarn.domain.models


import com.squareup.moshi.Json

data class MpesaPaymentDetails(
    @Json(name = "tillName")
    val tillName: String,
    @Json(name = "tillNumber")
    val tillNumber: Int
)