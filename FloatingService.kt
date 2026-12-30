package com.laziq.guard

import android.app.Service
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.provider.Settings
import android.view.*
import android.widget.TextView
import android.graphics.Color

class FloatingService : Service() {
    private var window: WindowManager? = null
    private var bubble: View? = null
    override fun onBind(intent: Intent?): IBinder? = null
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(41, makeNotification())
        if (!Settings.canDrawOverlays(this)) { stopSelf(); return START_NOT_STICKY }
        if (bubble == null) showBubble()
        return START_STICKY
    }
    private fun makeNotification(): Notification {
        val channelId = "laziq_guard_overlay"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "LAZIQ GUARD", NotificationManager.IMPORTANCE_LOW)
            (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).createNotificationChannel(channel)
        }
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) Notification.Builder(this, channelId) else Notification.Builder(this)
        return builder.setContentTitle("LAZIQ GUARD is active")
            .setContentText("Your floating discipline button is ready")
            .setSmallIcon(android.R.drawable.ic_lock_idle_lock)
            .build()
    }
    private fun showBubble() {
        window = getSystemService(WINDOW_SERVICE) as WindowManager
        val dot = TextView(this).apply {
            text = "Q"; textSize = 18f; setTextColor(Color.WHITE); gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(116, 72, 165)); elevation = 8f
            setOnClickListener { startActivity(Intent(this@FloatingService, EdgeActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
        }
        val params = WindowManager.LayoutParams(56, 56, WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT).apply {
            gravity = Gravity.TOP or Gravity.END; x = 12; y = 220
        }
        dot.setOnTouchListener(object : View.OnTouchListener {
            var downX = 0f; var downY = 0f; var startX = 0; var startY = 0; var moved = false
            override fun onTouch(v: View, e: MotionEvent): Boolean {
                when (e.action) {
                    MotionEvent.ACTION_DOWN -> { downX=e.rawX; downY=e.rawY; startX=params.x; startY=params.y; moved=false; return true }
                    MotionEvent.ACTION_MOVE -> {
                        if (kotlin.math.abs(e.rawX-downX)+kotlin.math.abs(e.rawY-downY)>12) moved=true
                        params.x = startX - (e.rawX-downX).toInt(); params.y = startY + (e.rawY-downY).toInt()
                        window?.updateViewLayout(dot, params); return true
                    }
                    MotionEvent.ACTION_UP -> {
                        if (!moved) startActivity(Intent(this@FloatingService, EdgeActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                        return true
                    }
                }; return false
            }
        })
        bubble = dot
        window?.addView(dot, params)
    }
    override fun onDestroy() { bubble?.let { window?.removeView(it) }; bubble = null; super.onDestroy() }
}
