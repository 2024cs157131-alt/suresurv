package com.earn.surveys.MobiEarn.domain.models.user

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class PaymentDetails(
    val paymentAdded: Boolean,
    @PrimaryKey(autoGenerate = false)
    val paymentMethod: String,
    val name: String,
    val phone: String
)