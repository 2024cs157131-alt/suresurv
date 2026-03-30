package com.earn.surveys.MobiEarn.domain.models


import com.squareup.moshi.Json

data class MoneyMaking(
    @Json(name = "description")
    val description: String,
    @Json(name = "method")
    val method: String
)