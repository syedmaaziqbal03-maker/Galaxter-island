package com.galaxter.island

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(40), dp(24), dp(24))
            setBackgroundColor(Color.rgb(12, 14, 20))
        }
        val title = TextView(this).apply {
            text = "GALAXTER ISLAND"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "Your smart notification island"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, dp(10), 0, dp(28))
        }
        val enable = Button(this).apply {
            text = "Enable Island"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")))
                } else {
                    startForegroundService(Intent(this@MainActivity, IslandService::class.java))
                }
            }
        }
        val disable = Button(this).apply {
            text = "Disable Island"
            setOnClickListener { stopService(Intent(this@MainActivity, IslandService::class.java)) }
        }
        val overlay = Button(this).apply {
            text = "Overlay permission settings"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")))
            }
        }
        val info = TextView(this).apply {
            text = "Allow display-over-other-apps permission, then tap Enable Island. This starter version displays battery and charging status. More features can be added in later updates."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, dp(24), 0, 0)
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(enable, LinearLayout.LayoutParams(-1, -2))
        root.addView(disable, LinearLayout.LayoutParams(-1, -2))
        root.addView(overlay, LinearLayout.LayoutParams(-1, -2))
        root.addView(info)
        setContentView(root)
    }
}
