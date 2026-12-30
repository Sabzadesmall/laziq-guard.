package com.laziq.guard

import android.content.Context
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object Store {
    private fun prefs(c: Context) = c.getSharedPreferences("laziq_guard", Context.MODE_PRIVATE)
    fun startDate(c: Context): LocalDate {
        val p = prefs(c)
        val saved = p.getString("start_date", null)
        if (saved != null) return LocalDate.parse(saved)
        val today = LocalDate.now()
        p.edit().putString("start_date", today.toString()).apply()
        return today
    }
    fun dayNumber(c: Context): Long = ChronoUnit.DAYS.between(startDate(c), LocalDate.now()) + 1
    fun lastChallenge(c: Context) = prefs(c).getString("last_challenge", "") ?: ""
    fun saveChallenge(c: Context, title: String) { prefs(c).edit().putString("last_challenge", title).apply() }
    fun completed(c: Context) = prefs(c).getInt("completed", 0)
    fun addCompleted(c: Context) { prefs(c).edit().putInt("completed", completed(c) + 1).apply() }
    fun escapes(c: Context) = prefs(c).getInt("escapes", 0)
    fun addEscape(c: Context) { prefs(c).edit().putInt("escapes", escapes(c) + 1).apply() }
    fun slips(c: Context) = prefs(c).getInt("slips", 0)
    fun addSlip(c: Context) { prefs(c).edit().putInt("slips", slips(c) + 1).apply() }
    fun resetStart(c: Context) { prefs(c).edit().putString("start_date", LocalDate.now().toString()).apply() }
    fun setOverlayEnabled(c: Context, yes: Boolean) { prefs(c).edit().putBoolean("overlay", yes).apply() }
    fun overlayEnabled(c: Context) = prefs(c).getBoolean("overlay", false)
}
