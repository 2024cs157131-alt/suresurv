package com.earn.surveys.MobiEarn.presentation.screens.welcomeSlides

import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.utils.Constants

sealed class Content(val slideImage: Int, val headerText: String, val subHeaderText: String) {
    data object FirstSlider : Content(
        R.drawable.welcome_image,
        "Welcome to ${Constants.APP_NAME}" ,
        "Where you can quickly earn money from expressing your opinion in variety of ways"
    )

    data object SecondSlider : Content(
        R.drawable.create_account,
        "Create your Profile",
        "Answer a few general questions so we could match you with the most relevant answers"
    )

    data object ThirdSlider : Content(
        R.drawable.referrer,
        "Earn from your Friends",
        "Earn up to ksh 60 on every survey your friend you refer to us completes"
    )
}
