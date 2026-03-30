package com.earn.surveys.MobiEarn

import android.app.Application
import android.util.Log
import com.bytedance.sdk.openadsdk.api.init.PAGConfig
import com.bytedance.sdk.openadsdk.api.init.PAGSdk
import com.facebook.FacebookSdk
import com.facebook.appevents.AppEventsLogger
import com.onesignal.OneSignal
import com.onesignal.debug.LogLevel
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

@HiltAndroidApp
class CricfyApp : Application() {

    lateinit var appOpenManager: AppOpenManager
    var isOneSignalReady = false

    override fun onCreate() {
        super.onCreate()

        appOpenManager = AppOpenManager(this)

        setupFacebookSDK()
        setupPangleSDK()
        fetchRemoteConfigAndInitOneSignal()
    }

    private fun setupFacebookSDK() {
        FacebookSdk.sdkInitialize(applicationContext)
        AppEventsLogger.activateApp(this)
        FacebookSdk.setAutoLogAppEventsEnabled(true)
        FacebookSdk.setAutoInitEnabled(true)
        Log.d("Facebook", "SDK Initialized")
    }

    private fun setupPangleSDK() {
        val config = PAGConfig.Builder()
            .appId(getString(R.string.pangle_app_id))
            .appIcon(R.mipmap.ic_launcher)
            .debugLog(false)
            .build()

        PAGSdk.init(this, config, object : PAGSdk.PAGInitCallback {
            override fun success() {
                Log.d("Pangle", "SDK Initialized")
                appOpenManager.loadAd()
            }
            override fun fail(code: Int, msg: String?) {
                Log.e("Pangle", "SDK Init Failed: $code $msg")
            }
        })
    }

    private fun fetchRemoteConfigAndInitOneSignal() {
        OneSignal.Debug.logLevel = LogLevel.NONE

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val jsonUrl = getString(R.string.json_config_url)
                val client = OkHttpClient()
                val request = Request.Builder().url(jsonUrl).build()
                val response = client.newCall(request).execute()
                val jsonStr = response.body?.string()

                if (jsonStr != null) {
                    val jsonObject = JSONObject(jsonStr)
                    val oneSignalAppId = jsonObject.optString("onesignal_id", "")
                    if (oneSignalAppId.isNotEmpty()) {
                        CoroutineScope(Dispatchers.Main).launch {
                            OneSignal.initWithContext(this@CricfyApp, oneSignalAppId)
                            isOneSignalReady = true
                            Log.d("OneSignal", "Initialized: $oneSignalAppId")
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e("CricfyApp", "Failed OneSignal fetch", e)
            }
        }
    }
}
