package com.example.myapplication.ui.info

import android.content.Context

object GoalPrefs {
    private const val PREF_NAME = "goal_prefs"

    fun saveGoal(context: Context, courseTitle: String, goal: Int) {
        val sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        sp.edit().putInt(courseTitle, goal).apply()
    }

    fun getGoal(context: Context, courseTitle: String): Int {
        val sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return sp.getInt(courseTitle, 60)
    }
}