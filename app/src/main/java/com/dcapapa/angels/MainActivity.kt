package com.dcapapa.angels

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.net.toUri

class MainActivity : Activity() {
    private val webAppUrl =
        "https://script.google.com/macros/s/AKfycbyEeE9dn9rT1H2kTyc-qd1_Pa31qFHG6b5mHU4Xq0AotNcfI1uh-_V8ScUB6W4Zwa8iOg/exec"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        openWebApp()
    }

    private fun openWebApp() {
        try {
            val customTabs = CustomTabsIntent.Builder()
                .setShowTitle(true)
                .setUrlBarHidingEnabled(false)
                .build()
            customTabs.launchUrl(this, webAppUrl.toUri())
            finish()
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "A supported browser (such as Chrome) is required to open DCAngelsApapa.",
                Toast.LENGTH_LONG
            ).show()
            finish()
        }
    }
}
