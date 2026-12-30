package com.laziq.guard

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class EdgeActivity : Activity() {
    private var current: Challenge? = null
    private lateinit var title: TextView
    private lateinit var detail: TextView
    private lateinit var meta: TextView
    private lateinit var status: TextView
    private val purple = Color.rgb(174, 132, 232)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val box = LinearLayout(this).apply { orientation = 1; gravity = Gravity.CENTER; setPadding(24, 24, 24, 24); setBackgroundColor(Color.rgb(24, 19, 34)) }
        title = TextView(this).apply { textSize = 25f; setTextColor(purple); gravity = Gravity.CENTER; setPadding(0,12,0,12) }
        detail = TextView(this).apply { textSize = 17f; setTextColor(Color.WHITE); gravity = Gravity.CENTER; setPadding(0,12,0,12) }
        meta = TextView(this).apply { textSize = 13f; setTextColor(Color.LTGRAY); gravity = Gravity.CENTER }
        status = TextView(this).apply { textSize = 14f; setTextColor(purple); gravity = Gravity.CENTER; setPadding(0,8,0,8) }
        box.addView(TextView(this).apply { text = "LAZIQ GUARD • URGE RESET"; textSize = 13f; setTextColor(Color.LTGRAY); gravity = Gravity.CENTER })
        box.addView(title); box.addView(detail); box.addView(meta); box.addView(status)
        fun button(text: String, action: () -> Unit) { box.addView(Button(this).apply { this.text = text; setOnClickListener { action() } }) }
        button("I COMPLETED IT — I'M GOOD") {
            Store.addCompleted(this); Store.addEscape(this)
            status.text = "Mission completed. Urge session closed. Good work."
            title.text = "YOU DID IT"
            detail.text = "Take a moment. Your progress is recorded."
            meta.text = ""
        }
        button("I COMPLETED IT — STILL IN AN EDGE") {
            Store.addCompleted(this); loadNext()
        }
        button("GIVE ME ANOTHER CHALLENGE") { loadNext() }
        button("CLOSE — I'M OK") { finish() }
        setContentView(box)
        loadNext()
    }
    private fun loadNext() {
        val next = ChallengeBank.next(Store.lastChallenge(this))
        current = next
        Store.saveChallenge(this, next.title)
        title.text = next.title
        detail.text = next.detail
        meta.text = "${next.category} • about ${next.minutes} min"
        status.text = "Do the mission, then tell the app how you're feeling."
    }
}
