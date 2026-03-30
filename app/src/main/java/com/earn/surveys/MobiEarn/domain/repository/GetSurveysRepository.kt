package com.earn.surveys.MobiEarn.domain.repository

import com.earn.surveys.MobiEarn.domain.models.Plan
import com.earn.surveys.MobiEarn.domain.models.WaziSurveys

interface GetSurveysRepository {
    suspend fun getSurveys() : WaziSurveys
    suspend fun getPlansAndPaymentsDetails() : Plan
}