package com.earn.surveys.MobiEarn.presentation.viewModels

import com.earn.surveys.MobiEarn.domain.models.Plan

data class PlansAndPaymentDetailsState(
    val message: String = "",
    val data: Plan? = null,
    val isLoading: Boolean = false
)