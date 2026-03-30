package com.earn.surveys.MobiEarn.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.earn.surveys.MobiEarn.domain.models.user.PaymentDetails
import com.earn.surveys.MobiEarn.domain.models.user.User
import com.earn.surveys.MobiEarn.utils.Converters

@Database(
    entities = [User::class, PaymentDetails::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class UwaziRoomDatabase : RoomDatabase() {
    abstract val userDao : UserDao
}