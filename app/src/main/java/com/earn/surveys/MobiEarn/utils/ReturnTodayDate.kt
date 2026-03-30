package com.earn.surveys.MobiEarn.utils

import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class ReturnTodayDate()  {
    fun todayDate() : String =
        LocalDateTime
            .now()
            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))

    fun todayWeekDay() : String =
        SimpleDateFormat(
            "EEE", Locale.ENGLISH
        ).format(System.currentTimeMillis())

}