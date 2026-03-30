package com.earn.surveys.MobiEarn.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.earn.surveys.MobiEarn.CricfyApp
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.databinding.SplashactivityBinding
// Note: We no longer import AdManager here

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: SplashactivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = SplashactivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Apply Animation
        val entranceAnim = AnimationUtils.loadAnimation(this, R.anim.splash_enter)
        binding.centerContainer.startAnimation(entranceAnim)

        // 2. Wait for Animation, then Try to Show Ad
        Handler(Looper.getMainLooper()).postDelayed({
            showSplashAd()
        }, 2000)
    }

    private fun showSplashAd() {
        // Access the global AppOpenManager from Application class
        val app = application as CricfyApp

        // Try to show the ad.
        // If ready, it shows. If not, it executes the callback immediately.
        app.appOpenManager.showAdIfAvailable {
            navigateToLanguage()
        }
    }

    private fun navigateToLanguage() {
        startActivity(Intent(this, LanguageActivity::class.java))
        finish()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }
}