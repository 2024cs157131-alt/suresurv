package com.earn.surveys.MobiEarn.domain.repository

import kotlinx.coroutines.flow.Flow

interface SharedPreferencesDatastoreRepository {
    suspend fun saveUserEmail(email: String)
    suspend fun getUserEmail() : Flow<String>
    suspend fun saveUserIsRegistered(registered: Boolean)
    suspend fun getUserIsRegistered() : Flow<Boolean>
    suspend fun saveUserLoggedOut(logOut: Boolean)
    suspend fun getUserLoggedOut() : Flow<Boolean>
    suspend fun saveShowLogoutDialog(show: Boolean)
    suspend fun getShowLogoutDialog() : Flow<Boolean>
    suspend fun setSurveysTaken(taken: Boolean)
    suspend fun getSurveysTaken() : Flow<Boolean>
    suspend fun saveSurveyId(surveyID: String)
    suspend fun getSurveyId(): Flow<String>
    suspend fun saveSurveyAmount(surveyAmount: String)
    suspend fun getSurveyAmount(): Flow<String>
    suspend fun saveShowSurveyAlertDialog(show: Boolean)
    suspend fun getShowSurveyAlertDialog() : Flow<Boolean>
    suspend fun saveShowPremiumAlertDialog(show: Boolean)
    suspend fun getShowPremiumAlertDialog() : Flow<Boolean>
    suspend fun savePlanIndex(planIndex: Int)
    suspend fun getPlanIndex(): Flow<Int>
    suspend fun saveShowVerifyPaymentsAlertDialog(show: Boolean)
    suspend fun getShowVerifyPaymentsAlertDialog() : Flow<Boolean>
    suspend fun saveMpesaCode(code: String)
    suspend fun getMpesaCode() : Flow<String>
}