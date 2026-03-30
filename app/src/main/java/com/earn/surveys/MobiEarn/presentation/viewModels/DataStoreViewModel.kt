package com.earn.surveys.MobiEarn.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.earn.surveys.MobiEarn.domain.repository.SharedPreferencesDatastoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltViewModel
class DataStoreViewModel @Inject constructor(private val sharedPreferencesDatastoreRepository: SharedPreferencesDatastoreRepository) :
    ViewModel() {

    fun saveUserEmail(email: String) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveUserEmail(email)
        }
    }

    fun getUserEmail(): Flow<String> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getUserEmail()
        }

    fun saveUserIsRegistered(registered: Boolean) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveUserIsRegistered(registered)
        }
    }

    fun getUserIsRegistered(): Flow<Boolean> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getUserIsRegistered()
        }

    fun saveUserLoggedOut(loggedOut: Boolean) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveUserLoggedOut(loggedOut)
        }
    }

    fun getUserLoggedOut(): Flow<Boolean> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getUserLoggedOut()
        }

    fun saveShowLoggedOutDialog(show: Boolean) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveShowLogoutDialog(show)
        }
    }

    fun getShowLoggedOutDialog(): Flow<Boolean> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getShowLogoutDialog()
        }

    fun saveSurveyTaken(taken: Boolean) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.setSurveysTaken(taken)
        }
    }

    fun getSurveyTaken(): Flow<Boolean> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getSurveysTaken()
        }

    fun saveSurveyId(surveyID: String) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveSurveyId(surveyID)
        }
    }

    fun getSurveyId(): Flow<String> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getSurveyId()
        }

    fun saveSurveyAmount(surveyAmount: String) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveSurveyAmount(surveyAmount)
        }
    }

    fun getSurveyAmount(): Flow<String> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getSurveyAmount()
        }

    fun saveSurveyAlertDialog(show: Boolean) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveShowSurveyAlertDialog(show)
        }
    }

    fun getSurveyAlertDialog(): Flow<Boolean> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getShowSurveyAlertDialog()
        }


    fun savePremiumAlertDialog(show: Boolean) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveShowPremiumAlertDialog(show)
        }
    }

    fun getPremiumAlertDialog(): Flow<Boolean> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getShowPremiumAlertDialog()
        }

    fun savePlanIndex(planIndex: Int) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.savePlanIndex(planIndex)
        }
    }

    fun getPlanIndex(): Flow<Int> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getPlanIndex()
        }

    fun saveShowPaymentDialog(show: Boolean) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveShowVerifyPaymentsAlertDialog(show)
        }
    }

    fun getShowPaymentDialog() : Flow<Boolean> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getShowVerifyPaymentsAlertDialog()
        }

    fun saveMpesaCode(code: String) {
        viewModelScope.launch {
            sharedPreferencesDatastoreRepository.saveMpesaCode(code)
        }
    }

    fun getMpesaCode() : Flow<String> =
        runBlocking {
            sharedPreferencesDatastoreRepository.getMpesaCode()
        }

}