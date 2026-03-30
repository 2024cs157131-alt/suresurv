package com.earn.surveys.MobiEarn.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.earn.surveys.MobiEarn.R

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily(Font(R.font.quicksand_regular)),
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    ),

    bodyMedium  = TextStyle(
        fontFamily = FontFamily(Font(R.font.quicksand_medium)),
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 13.sp,
        letterSpacing = 0.5.sp
    ),
    bodySmall  = TextStyle(
        fontFamily = FontFamily(Font(R.font.quicksand_medium)),
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 13.sp,
        letterSpacing = 0.5.sp
    ),

    titleLarge = TextStyle(
        fontFamily = FontFamily(Font(R.font.quicksand_bold)),
        fontWeight = FontWeight.ExtraBold,
        fontSize = 20.sp,
        lineHeight = 21.sp,
        letterSpacing = 0.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily(Font(R.font.quicksand_bold)),
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        lineHeight = 15.sp,
        letterSpacing = 0.5.sp
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily(Font(R.font.quicksand_regular)),
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.5.sp
    )

)