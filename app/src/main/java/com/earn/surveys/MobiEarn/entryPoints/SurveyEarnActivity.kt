package com.earn.surveys.MobiEarn.entryPoints

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.facebook.appevents.AppEventsLogger
import com.google.android.play.core.review.ReviewException
import com.google.android.play.core.review.ReviewManager
import com.google.android.play.core.review.ReviewManagerFactory
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationSetUp
import com.earn.surveys.MobiEarn.presentation.ui.theme.UwaziSurveysTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * The main Compose activity for MobiEarn survey functionality.
 * Launched from TeamActivity after the user selects a survey category.
 * Contains full survey app: auth, surveys, earnings, referrals, profile.
 */
@AndroidEntryPoint
class SurveyEarnActivity : ComponentActivity() {

    private lateinit var reviewManager: ReviewManager
    private lateinit var appEventsLogger: AppEventsLogger

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        reviewManager = ReviewManagerFactory.create(this)
        appEventsLogger = AppEventsLogger.newLogger(this)

        // Survey category passed from TeamActivity (optional, for future use)
        val fundType = intent.getStringExtra("FUND_TYPE") ?: "General Survey"
        val userRegion = intent.getStringExtra("USER_REGION") ?: ""

        setContent {
            UwaziSurveysTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navHostController = rememberNavController()
                    NavigationSetUp(navHostController = navHostController)
                }
            }
        }

        appEventsLogger.logEvent("survey_app_opened")
    }

    fun startInAppReviewFlow() {
        val request = reviewManager.requestReviewFlow()
        request.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val reviewInfo = task.result
                reviewManager.launchReviewFlow(this, reviewInfo)
            }
        }
    }
}
