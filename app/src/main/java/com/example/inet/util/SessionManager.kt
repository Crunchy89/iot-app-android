package com.example.inet.util

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_LOGGED_IN, value).apply()

    var roomNumber: String
        get() = prefs.getString(KEY_ROOM, "") ?: ""
        set(value) = prefs.edit().putString(KEY_ROOM, value).apply()

    fun login(room: String) {
        prefs.edit()
            .putBoolean(KEY_LOGGED_IN, true)
            .putString(KEY_ROOM, room)
            .apply()
    }

    fun logout() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREFS_NAME = "demo_session"
        private const val KEY_LOGGED_IN = "logged_in"
        private const val KEY_ROOM = "room_number"
    }
}
