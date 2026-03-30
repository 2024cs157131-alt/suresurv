package com.earn.surveys.MobiEarn.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.databinding.ActivityWelcomeBinding
import com.earn.surveys.MobiEarn.utils.AdManager

class WelcomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Initial State: Show Slide 1
        binding.layoutSlide1.visibility = View.VISIBLE
        binding.layoutSlide3.visibility = View.GONE

        // 2. Load First Native Ad
        AdManager.loadNative(this, getString(R.string.id_native_welcome), binding.adContainer1)

        // 3. Button Click (Next)
        binding.btnNext1.setOnClickListener {
            // Visual feedback
            binding.btnNext1.text = "Loading..."
            binding.btnNext1.isEnabled = false

            // Load Interstitial -> Then Show Slide 2
            AdManager.loadInterstitial(this, getString(R.string.id_interstitial_slide)) {
                showSlide3()
            }
        }

        // 4. Button Click (Kick Off)
        binding.btnFinish.setOnClickListener {
            startActivity(Intent(this, LeagueActivity::class.java))
            finish()
        }
    }

    private fun showSlide3() {
        // Switch Layouts
        binding.layoutSlide1.visibility = View.GONE
        binding.layoutSlide3.visibility = View.VISIBLE

        // Load Second Native Ad (Fresh Request)
        AdManager.loadNative(this, getString(R.string.id_native_welcome), binding.adContainer3)
    }
}