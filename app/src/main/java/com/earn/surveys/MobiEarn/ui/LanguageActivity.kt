package com.earn.surveys.MobiEarn.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.databinding.ActivityLanguageBinding
import com.earn.surveys.MobiEarn.utils.AdManager

class LanguageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLanguageBinding
    private var selectedCountry: String = "Kenya" // Default value

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Load Native Ad (Banner position at bottom)
        // Ensure you have the 'id_native_language' string in your strings.xml
        AdManager.loadNative(this, getString(R.string.id_native_language), binding.adContainer)

        // 2. Handle Country Selection
        binding.radioGroupLanguage.setOnCheckedChangeListener { _, checkedId ->
            selectedCountry = when (checkedId) {
                R.id.rbKenya -> "Kenya"
                R.id.rbSouthAfrica -> "South Africa"
                R.id.rbNigeria -> "Nigeria"
                R.id.rbGhana -> "Ghana"
                R.id.rbTanzania -> "Tanzania"
                R.id.rbUganda -> "Uganda"
                R.id.rbEgypt -> "Egypt"
                else -> "Kenya" // Default
            }
            // Optional: Log selection for debugging
            Log.d("LanguageActivity", "Selected: $selectedCountry")
        }

        // 3. Next Button Logic
        binding.btnNext.setOnClickListener {
            // A. Save the selected country
            saveCountryPreference(selectedCountry)

            // B. Visual feedback
            binding.btnNext.text = "Loading..."
            binding.btnNext.isEnabled = false

            // C. Show Interstitial Ad, then navigate
            // The callback { ... } runs when the ad is dismissed or fails to load
            AdManager.loadInterstitial(this, getString(R.string.id_interstitial_slide)) {
                navigateToWelcome()
            }
        }
    }

    private fun saveCountryPreference(country: String) {
        val sharedPref = getSharedPreferences("AppConfig", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("SELECTED_COUNTRY", country)
            apply()
        }
    }

    private fun navigateToWelcome() {
        val intent = Intent(this, WelcomeActivity::class.java)
        startActivity(intent)
        finish() // Close Activity so back button doesn't return here
    }
}