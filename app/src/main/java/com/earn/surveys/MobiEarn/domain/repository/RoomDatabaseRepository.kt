package com.earn.surveys.MobiEarn.domain.repository

import com.earn.surveys.MobiEarn.domain.models.user.PaymentDetails
import com.earn.surveys.MobiEarn.domain.models.user.User
import kotlinx.coroutines.flow.Flow

interface RoomDatabaseRepository {
    suspend fun upsertUser(user: User)
    suspend fun deleteUser(user: User)
    fun getUser(userEmail: String): Flow<List<User>>
    suspend fun upsertPaymentDetails(paymentDetails: PaymentDetails)
    fun getPaymentsDetails(): Flow<PaymentDetails>
    fun getUserByReferralCode(referralCode: String): Flow<List<User>>
    fun getUsersReferredBy(referralCode: String): Flow<List<User>>
}
