package com.laziq.guard

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val purple = Color.rgb(174, 132, 232)
    private val bg = Color.rgb(20, 17, 29)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        render()
    }
    private fun render() {
        val root = LinearLayout(this).apply { orientation = 1; setPadding(24, 36, 24, 24); setBackgroundColor(bg) }
        fun label(s: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false) = TextView(this).apply {
            text = s; textSize = size; setTextColor(color); if (bold) setTypeface(null, 1); setPadding(0, 8, 0, 8)
        }
        root.addView(label("LAZIQ GUARD", 26f, purple, true))
        root.addView(label("YOUR PERSONAL DISCIPLINE COMPANION", 11f, Color.LTGRAY))
        root.addView(label("DAY ${Store.dayNumber(this)}", 34f, Color.WHITE, true))
        root.addView(label("Challenges completed: ${Store.completed(this)}    Urge escapes: ${Store.escapes(this)}", 14f, Color.LTGRAY))
        root.addView(label("Your day count updates automatically from your start date.", 13f, Color.LTGRAY))
        val edge = Button(this).apply { text = "I'M IN AN EDGE"; setOnClickListener { startActivity(Intent(this@MainActivity, EdgeActivity::class.java)) } }
        root.addView(edge)
        val overlay = Button(this).apply {
            text = if (Settings.canDrawOverlays(this@MainActivity)) "TURN FLOATING DOT ON" else "ALLOW FLOATING DOT"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
                } else {
                    Store.setOverlayEnabled(this@MainActivity, true)
                    startForegroundService(Intent(this@MainActivity, FloatingService::class.java))
                    Toast.makeText(this@MainActivity, "Floating dot enabled", Toast.LENGTH_SHORT).show()
                }
            }
        }
        root.addView(overlay)
        val reset = Button(this).apply {
            text = "SET DAY 1 FROM TODAY"
            setOnClickListener {
                Store.resetStart(this@MainActivity); render()
                Toast.makeText(this@MainActivity, "Journey start date reset", Toast.LENGTH_SHORT).show()
            }
        }
        root.addView(reset)
        root.addView(label("Offline-first • No account • No subscription", 12f, Color.GRAY))
        setContentView(ScrollView(this).apply { addView(root) })
    }
}
