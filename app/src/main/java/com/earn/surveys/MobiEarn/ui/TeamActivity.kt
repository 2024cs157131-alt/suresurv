package com.earn.surveys.MobiEarn.ui

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.databinding.ActivityTeamBinding
import com.earn.surveys.MobiEarn.entryPoints.SurveyEarnActivity
import com.earn.surveys.MobiEarn.utils.AdManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

class TeamActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTeamBinding
    private var selectedRegion: String = "Kenya"
    private val client = OkHttpClient()
    private var loadingSpinner: ProgressBar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTeamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Hide EVERYTHING initially
        binding.contentScroll.visibility = View.GONE
        binding.btnProceedSingle.visibility = View.GONE
        binding.tvSubHeader.visibility = View.GONE

        // 2. Add and show a temporary loading spinner
        setupLoadingSpinner()

        // 3. Get Selected County
        selectedRegion = intent.getStringExtra("SELECTED_COUNTY") ?: "Kenya"
        binding.tvLeagueName.text = "$selectedRegion REGION".uppercase()

        // 4. Load Native Ad
        AdManager.loadNative(this, getString(R.string.id_native_team), binding.adContainer)

        // 5. Fetch Config
        fetchConfigAndSetupUI()

        // 6. Click Logic for Surveys (Using original btnTeam IDs)
        binding.btnTeam1.setOnClickListener { openFundApplication("Products") }
        binding.btnTeam2.setOnClickListener { openFundApplication("Tech & Gadgets") }
        binding.btnTeam3.setOnClickListener { openFundApplication("Health & Lifestyle") }
        binding.btnTeam4.setOnClickListener { openFundApplication("Travel & Tourism") }
        binding.btnTeam5.setOnClickListener { openFundApplication("Entertainment") }
        binding.btnTeam6.setOnClickListener { openFundApplication("Finance") }

        // 7. Click Logic for "Proceed" Button
        binding.btnProceedSingle.setOnClickListener {
            openFundApplication("General Survey")
        }
    }

    private fun setupLoadingSpinner() {
        loadingSpinner = ProgressBar(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                gravity = Gravity.CENTER
            }
        }
        (binding.root as android.view.ViewGroup).addView(loadingSpinner)
    }

    private fun fetchConfigAndSetupUI() {
        val jsonUrl = getString(R.string.json_config_url)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val request = Request.Builder().url(jsonUrl).build()
                val response = client.newCall(request).execute()
                val jsonStr = response.body?.string()

                if (jsonStr != null) {
                    val jsonObject = JSONObject(jsonStr)
                    val showCategories = jsonObject.optBoolean("show_categories", true)

                    withContext(Dispatchers.Main) {
                        if (!isFinishing && !isDestroyed) {
                            updateUI(showCategories)
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) { updateUI(true) }
            }
        }
    }

    private fun updateUI(showCategories: Boolean) {
        // Hide Spinner
        loadingSpinner?.visibility = View.GONE

        // Reveal the SubHeader
        binding.tvSubHeader.visibility = View.VISIBLE

        if (showCategories) {
            // SHOW CATEGORIES (Grid) - Updated Text
            binding.tvSubHeader.text = "SELECT SURVEY CATEGORY"
            binding.contentScroll.visibility = View.VISIBLE
            binding.btnProceedSingle.visibility = View.GONE
        } else {
            // SHOW SINGLE BUTTON - Updated Text
            binding.tvSubHeader.text = "Proceed With SurveyEarn"
            binding.contentScroll.visibility = View.GONE
            binding.btnProceedSingle.visibility = View.VISIBLE
        }
    }

    private fun openFundApplication(fundType: String) {
        // Updated Toast messages for Surveys
        val msg = if (fundType == "General Survey") "Loading surveys..." else "Finding $fundType surveys..."
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

        AdManager.loadInterstitial(this, getString(R.string.id_interstitial_slide)) {
            // Launch MobiEarn survey app (Compose) after interstitial
            val intent = Intent(this, SurveyEarnActivity::class.java)
            intent.putExtra("FUND_TYPE", fundType)
            intent.putExtra("USER_REGION", selectedRegion)
            startActivity(intent)
        }
    }
}