package com.earn.surveys.MobiEarn.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.earn.surveys.MobiEarn.domain.models.user.PaymentDetails
import com.earn.surveys.MobiEarn.domain.models.user.User
import com.earn.surveys.MobiEarn.domain.repository.RoomDatabaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RoomDatabaseViewModel @Inject constructor(private val roomDatabaseRepository: RoomDatabaseRepository)
    : ViewModel() {

    fun upsertUser(user: User) {
        viewModelScope.launch {
            roomDatabaseRepository.upsertUser(user)
        }
    }

    fun deleteUser(user: User) {
        viewModelScope.launch {
            roomDatabaseRepository.deleteUser(user)
        }
    }

    fun getUser(userEmail: String) =
        roomDatabaseRepository.getUser(userEmail)

    fun upsertPaymentDetails(paymentDetails: PaymentDetails) {
        viewModelScope.launch {
            roomDatabaseRepository.upsertPaymentDetails(paymentDetails)
        }
    }

    fun getPaymentDetails() = roomDatabaseRepository.getPaymentsDetails()

    fun getUserByReferralCode(referralCode: String) =
        roomDatabaseRepository.getUserByReferralCode(referralCode)

    fun getUsersReferredBy(referralCode: String) =
        roomDatabaseRepository.getUsersReferredBy(referralCode)
}
