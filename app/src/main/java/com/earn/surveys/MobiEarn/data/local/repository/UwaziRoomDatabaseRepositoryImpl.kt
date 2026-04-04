package com.earn.surveys.MobiEarn.data.local.repository

import com.earn.surveys.MobiEarn.data.local.UserDao
import com.earn.surveys.MobiEarn.domain.models.user.PaymentDetails
import com.earn.surveys.MobiEarn.domain.models.user.User
import com.earn.surveys.MobiEarn.domain.repository.RoomDatabaseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UwaziRoomDatabaseRepositoryImpl @Inject constructor(private val userDao: UserDao) : RoomDatabaseRepository {
    override suspend fun upsertUser(user: User) {
        userDao.insertUser(user)
    }

    override suspend fun deleteUser(user: User) {
        userDao.deleteUser(user)
    }

    override fun getUser(userEmail: String): Flow<List<User>> =
        userDao.getUser(userEmail)

    override suspend fun upsertPaymentDetails(paymentDetails: PaymentDetails) {
        userDao.upsertPaymentsDetails(paymentDetails)
    }

    override fun getPaymentsDetails(): Flow<PaymentDetails> =
        userDao.getUserPaymentDetails()

    override fun getUserByReferralCode(referralCode: String): Flow<List<User>> =
        userDao.getUserByReferralCode(referralCode)

    override fun getUsersReferredBy(referralCode: String): Flow<List<User>> =
        userDao.getUsersReferredBy(referralCode)
}
