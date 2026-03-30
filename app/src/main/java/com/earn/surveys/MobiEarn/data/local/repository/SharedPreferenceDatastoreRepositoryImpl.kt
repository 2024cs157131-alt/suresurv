package com.earn.surveys.MobiEarn.data.local.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.earn.surveys.MobiEarn.domain.repository.SharedPreferencesDatastoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

const val WAZI_DATASTORE = "wazi_datastore"
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = WAZI_DATASTORE)
class SharedPreferenceDatastoreRepositoryImpl @Inject constructor(private val context: Context) : SharedPreferencesDatastoreRepository {
    companion object {
        val REGISTERED = booleanPreferencesKey("REGISTERED")
        val LOGGED_OUT = booleanPreferencesKey("LOGGED_OUT")
        val LOGGED_OUT_DIALOG = booleanPreferencesKey("LOGGED_OUT_DIALOG")
        val SURVEY_ALERT_DIALOG = booleanPreferencesKey("SURVEY_ALERT_DIALOG")
        val PREMIUM_ALERT_DIALOG = booleanPreferencesKey("PREMIUM_ALERT_DIALOG")
        val EMAIL = stringPreferencesKey("EMAIL")
        val SURVEY_TAKEN = booleanPreferencesKey("SURVEY_TAKEN")
        val SURVEY_ID = stringPreferencesKey("SURVEY_ID")
        val SURVEY_AMOUNT = stringPreferencesKey("SURVEY_AMOUNT")
        val PLAN_INDEX = intPreferencesKey("PLAN_INDEX")
        val VERIFY_PAYMENT_DIALOG = booleanPreferencesKey("VERIFY_PAYMENT_DIALOG")
        val MPESA_CODE = stringPreferencesKey("MPESA_CODE")
    }

    override suspend fun saveUserEmail(email: String) {
        context.dataStore.edit { preference ->
            preference[EMAIL] = email
        }
    }

    override suspend fun getUserEmail(): Flow<String> =
        context.dataStore.data.catch { exceptions ->
            if (exceptions is IOException){
                emit(emptyPreferences())
            }else throw exceptions
        }.map { preference ->
            preference[EMAIL] ?: ""
        }

    override suspend fun saveUserIsRegistered(registered: Boolean) {
        context.dataStore.edit { preference ->
            preference[REGISTERED] = registered
        }
    }

    override suspend fun getUserIsRegistered(): Flow<Boolean> =
        context.dataStore.data.catch { exceptions ->
            if (exceptions is IOException){
                emit(emptyPreferences())
            }else
                throw exceptions
        }.map { preferences->
            preferences[REGISTERED] ?: false
        }

    override suspend fun saveUserLoggedOut(logOut: Boolean) {
        context.dataStore.edit { preference ->
            preference[LOGGED_OUT] = logOut
        }
    }

    override suspend fun getUserLoggedOut(): Flow<Boolean> =
        context.dataStore.data.catch { exceptions ->
            if (exceptions is IOException){
                emit(emptyPreferences())
            }else
                throw exceptions
        }.map { preferences->
            preferences[LOGGED_OUT] ?: false
        }

    override suspend fun saveShowLogoutDialog(show: Boolean) {
        context.dataStore.edit { preferences ->
           preferences[LOGGED_OUT_DIALOG] = show
        }
    }

    override suspend fun getShowLogoutDialog(): Flow<Boolean> =
        context.dataStore.data.catch { exception ->
            if (exception is IOException){
                emit(emptyPreferences())
            }else
                throw exception
        }.map {
            it[LOGGED_OUT_DIALOG] ?: false
        }

    override suspend fun setSurveysTaken(taken: Boolean) {
       context.dataStore.edit { preference ->
           preference[SURVEY_TAKEN] = taken
       }
    }

    override suspend fun getSurveysTaken(): Flow<Boolean> =
        context.dataStore.data.catch { exceptions ->
            if (exceptions is IOException){
                emit(emptyPreferences())
            }else{
                throw exceptions
            }
        }.map { preference ->
            preference[SURVEY_TAKEN] ?: false
        }

    override suspend fun saveSurveyId(surveyID: String) {
        context.dataStore.edit {
           it[SURVEY_ID] = surveyID
        }
    }

    override suspend fun getSurveyId(): Flow<String> =
        context.dataStore.data.catch { exceptions ->
            if (exceptions is IOException){
                emit(emptyPreferences())
            }
            else{
                throw exceptions
            }
        }.map {
            it[SURVEY_ID] ?: "1"
        }

    override suspend fun saveSurveyAmount(surveyAmount: String) {
        context.dataStore.edit {
            it[SURVEY_AMOUNT] = surveyAmount
        }
    }

    override suspend fun getSurveyAmount(): Flow<String> =
    context.dataStore.data.catch { exceptions ->
        if (exceptions is IOException){
            emit(emptyPreferences())
        }
        else{
            throw exceptions
        }
    }.map {
        it[SURVEY_AMOUNT] ?: "0"
    }

    override suspend fun saveShowSurveyAlertDialog(show: Boolean) {
        context.dataStore.edit {
            it[SURVEY_ALERT_DIALOG] = show
        }
    }

    override suspend fun getShowSurveyAlertDialog(): Flow<Boolean> =
        context.dataStore.data.catch { exceptions ->
           if (exceptions is IOException){
               emit(emptyPreferences())
           }else throw exceptions
        }.map {
            it[SURVEY_ALERT_DIALOG] ?: false
        }

    override suspend fun saveShowPremiumAlertDialog(show: Boolean) {
        context.dataStore.edit {
            it[PREMIUM_ALERT_DIALOG] = show
        }
    }

    override suspend fun getShowPremiumAlertDialog(): Flow<Boolean> =
        context.dataStore.data.catch { exceptions ->
            if (exceptions is IOException){
                emit(emptyPreferences())
            }else throw exceptions
        }.map {
            it[PREMIUM_ALERT_DIALOG] ?: false
        }

    override suspend fun savePlanIndex(planIndex: Int) {
        context.dataStore.edit {
            it[PLAN_INDEX] = planIndex
        }
    }

    override suspend fun getPlanIndex(): Flow<Int> =
        context.dataStore.data.catch { exceptions ->
            if(exceptions is IOException) emit(emptyPreferences())
            else throw exceptions
        }.map {
            it[PLAN_INDEX] ?: 1
        }

    override suspend fun saveShowVerifyPaymentsAlertDialog(show: Boolean) {
        context.dataStore.edit {
            it[VERIFY_PAYMENT_DIALOG] = show
        }
    }

    override suspend fun getShowVerifyPaymentsAlertDialog(): Flow<Boolean> =
        context.dataStore.data.catch { exceptions ->
            if (exceptions is IOException) emit(emptyPreferences())
            else throw exceptions
        }.map {
            it[VERIFY_PAYMENT_DIALOG] ?: false
        }

    override suspend fun saveMpesaCode(code: String) {
        context.dataStore.edit {
            it[MPESA_CODE] = code
        }
    }

    override suspend fun getMpesaCode(): Flow<String> =
        context.dataStore.data.catch { exceptions ->
            if (exceptions is IOException) emit(emptyPreferences())
            else throw exceptions
        }.map {
            it[MPESA_CODE] ?: "DSGHTRD453"
        }
}