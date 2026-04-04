package com.earn.surveys.MobiEarn.domain.models.user

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class User(
    val fullName: String,
    @PrimaryKey(autoGenerate = false)
    val email: String,
    val password: String,
    val phoneNumber: Int,
    var accountPlan: Int,
    val referralID: String,
    var lastSurveyTakenDate: String,
    var numberOfSurveysTaken: Int,
    var surveys: List<SurveyTaken>,
    @ColumnInfo(defaultValue = "")
    val referredBy: String = ""
)
