package com.earn.surveys.MobiEarn.data.remote

import com.earn.surveys.MobiEarn.domain.models.Plan
import com.earn.surveys.MobiEarn.domain.models.WaziSurveys
import retrofit2.http.GET

interface KuaSurveysApi {
    @GET("/SurveysDetails/surveys.json")
    suspend fun getSurveys() : WaziSurveys

    @GET("/SurveysDetails/packages.json")
    suspend fun getPlansAndPaymentsDetails() : Plan
}