package com.earn.surveys.MobiEarn.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import com.earn.surveys.MobiEarn.domain.models.user.PaymentDetails
import com.earn.surveys.MobiEarn.domain.models.user.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Upsert
    suspend fun insertUser(user: User)

    @Delete
    suspend fun deleteUser(user: User)

    @Upsert
    suspend fun upsertPaymentsDetails(paymentDetails: PaymentDetails)

    @Query("SELECT * FROM user WHERE email LIKE :userEmail")
    fun getUser(userEmail: String): Flow<List<User>>

    @Query("SELECT * FROM paymentdetails")
    fun getUserPaymentDetails(): Flow<PaymentDetails>

    @Query("SELECT * FROM user WHERE referralID = :referralCode LIMIT 1")
    fun getUserByReferralCode(referralCode: String): Flow<List<User>>

    @Query("SELECT * FROM user WHERE referredBy = :referralCode")
    fun getUsersReferredBy(referralCode: String): Flow<List<User>>
}
