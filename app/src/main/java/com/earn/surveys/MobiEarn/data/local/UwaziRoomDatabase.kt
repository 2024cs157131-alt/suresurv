package com.earn.surveys.MobiEarn.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.earn.surveys.MobiEarn.domain.models.user.PaymentDetails
import com.earn.surveys.MobiEarn.domain.models.user.User
import com.earn.surveys.MobiEarn.utils.Converters

@Database(
    entities = [User::class, PaymentDetails::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class UwaziRoomDatabase : RoomDatabase() {
    abstract val userDao: UserDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE user ADD COLUMN referredBy TEXT NOT NULL DEFAULT ''")
            }
        }
    }
}
