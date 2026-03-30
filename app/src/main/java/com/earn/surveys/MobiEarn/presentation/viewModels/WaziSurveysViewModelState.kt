package com.earn.surveys.MobiEarn.presentation.viewModels

import com.earn.surveys.MobiEarn.domain.models.WaziSurveys

data class WaziSurveysViewModelState(
    val message: String = "",
    val data: WaziSurveys? = null,
    val isLoading: Boolean = false
)
