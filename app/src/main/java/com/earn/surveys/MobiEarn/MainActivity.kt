package com.earn.surveys.MobiEarn

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.play.core.review.ReviewManagerFactory
import com.onesignal.OneSignal
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 1. Initialize UI (Edge-to-Edge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 2. Request In-App Review
        // Note: This won't show *every* time. Google handles the quota automatically.
        askForReview()

        // 3. Request OneSignal Permission (Safely)
        requestOneSignalPermission()
    }

    private fun askForReview() {
        val reviewManager = ReviewManagerFactory.create(this)
        val request = reviewManager.requestReviewFlow()

        request.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                // We got the ReviewInfo object
                val reviewInfo = task.result
                val flow = reviewManager.launchReviewFlow(this, reviewInfo)
                flow.addOnCompleteListener { _ ->
                    // The flow has finished. The API does not indicate whether the user
                    // reviewed or not, or even whether the review dialog was shown.
                    Log.d("InAppReview", "Review flow completed")
                }
            } else {
                Log.e("InAppReview", "Review request failed")
            }
        }
    }

    private fun requestOneSignalPermission() {
        CoroutineScope(Dispatchers.Main).launch {
            // OPTIONAL: If you are keeping the remote fetch in Application class,
            // we give it a small delay to allow the network call to finish.
            // If you hardcode the ID in App class, you can remove this delay.
            delay(3000)

            if (OneSignal.User.pushSubscription.optedIn == true) {
                Log.d("OneSignal", "Already subscribed")
            } else {
                OneSignal.Notifications.requestPermission(true)
            }
        }
    }
}