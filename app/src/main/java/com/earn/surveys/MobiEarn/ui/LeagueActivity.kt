package com.earn.surveys.MobiEarn.ui

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.databinding.ActivityLeagueBinding
import com.earn.surveys.MobiEarn.utils.AdManager

class LeagueActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLeagueBinding
    private var selectedCounty: String = ""

    // List of all 47 Counties
    private val counties = listOf(
        "Mombasa", "Kwale", "Kilifi", "Tana River", "Lamu", "Taita/Taveta",
        "Garissa", "Wajir", "Mandera", "Marsabit", "Isiolo", "Meru",
        "Tharaka-Nithi", "Embu", "Kitui", "Machakos", "Makueni", "Nyandarua",
        "Nyeri", "Kirinyaga", "Murang'a", "Kiambu", "Turkana", "West Pokot",
        "Samburu", "Trans Nzoia", "Uasin Gishu", "Elgeyo/Marakwet", "Nandi",
        "Baringo", "Laikipia", "Nakuru", "Narok", "Kajiado", "Kericho",
        "Bomet", "Kakamega", "Vihiga", "Bungoma", "Busia", "Siaya",
        "Kisumu", "Homa Bay", "Migori", "Kisii", "Nyamira", "Nairobi City"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLeagueBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Populate the RadioGroup dynamically with 47 Counties
        populateCounties()

        // 2. Load Native Ad
        AdManager.loadNative(this, getString(R.string.id_native_league), binding.adContainer)

        // 3. RadioGroup Listener
        binding.rgLeagues.setOnCheckedChangeListener { _, checkedId ->
            val radioButton = findViewById<RadioButton>(checkedId)
            if (radioButton != null) {
                // Get the text without the number prefix (e.g., "001. Mombasa" -> "Mombasa")
                selectedCounty = radioButton.tag.toString()
            }
        }

        // 4. Continue Button with Interstitial Ad
        binding.btnNext.setOnClickListener {
            if (selectedCounty.isEmpty()) {
                Toast.makeText(this, "Please select your county", Toast.LENGTH_SHORT).show()
            } else {
                navigateToNextScreen()
            }
        }
    }

    private fun populateCounties() {
        for ((index, countyName) in counties.withIndex()) {
            val countyCode = index + 1
            val formattedCode = String.format("%03d", countyCode) // e.g., 001, 047

            // FIXED LINE: Use 'this' (the Activity context) instead of ContextThemeWrapper.
            // Since your Activity is an AppCompatActivity, it already contains the correct styles.
            val rb = RadioButton(this)

            // Set Layout Params (Margins)
            val params = android.widget.RadioGroup.LayoutParams(
                android.widget.RadioGroup.LayoutParams.MATCH_PARENT,
                android.widget.RadioGroup.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 24) // Bottom margin
            rb.layoutParams = params

            // Apply Styles matching your previous XML
            rb.text = "$formattedCode. $countyName"
            rb.tag = countyName // Store clean name in tag
            rb.setTextColor(Color.WHITE)
            rb.textSize = 18f
            rb.typeface = android.graphics.Typeface.DEFAULT_BOLD

            // Set Background and Check Mark
            rb.setBackgroundResource(R.drawable.bg_radio_selector)
            rb.setButtonDrawable(android.R.color.transparent) // Hide default circle icon
            rb.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_radio_check, 0)

            // Add Padding
            val padding = dpToPx(20)
            rb.setPadding(padding, padding, padding, padding)

            // Add to RadioGroup
            binding.rgLeagues.addView(rb)
        }
    }

    private fun navigateToNextScreen() {
        binding.btnNext.text = "Loading..."
        binding.btnNext.isEnabled = false

        AdManager.loadInterstitial(this, getString(R.string.id_interstitial_slide)) {
            // Navigate to TeamActivity
            val intent = Intent(this, TeamActivity::class.java)
            intent.putExtra("SELECTED_COUNTY", selectedCounty)
            startActivity(intent)
        }
    }

    // Helper to convert DP to Pixels
    private fun dpToPx(dp: Int): Int {
        return (dp * resources.displayMetrics.density).toInt()
    }
}