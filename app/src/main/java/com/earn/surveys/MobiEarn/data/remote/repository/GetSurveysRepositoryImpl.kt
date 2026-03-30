package com.earn.surveys.MobiEarn.data.remote.repository

import com.earn.surveys.MobiEarn.data.remote.KuaSurveysApi
import com.earn.surveys.MobiEarn.domain.models.Plan
import com.earn.surveys.MobiEarn.domain.models.WaziSurveys
import com.earn.surveys.MobiEarn.domain.repository.GetSurveysRepository
import javax.inject.Inject

class GetSurveysRepositoryImpl @Inject constructor(private val api: KuaSurveysApi) :
    GetSurveysRepository {
    override suspend fun getSurveys(): WaziSurveys = api.getSurveys()
    override suspend fun getPlansAndPaymentsDetails(): Plan = api.getPlansAndPaymentsDetails()
}