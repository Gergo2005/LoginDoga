package com.example.test.ui.screens

import android.content.Context

class UserRepository(context: Context) {

    private val prefs = context.getSharedPreferences("user", Context.MODE_PRIVATE)

    fun login(user: User, stayLoggedIn: Boolean): Boolean {
        if (user.username.isBlank() || user.password.isBlank()) return false

        prefs.edit().apply {
            putString("username", user.username)
            putString("password", user.password)
            putBoolean("stay", stayLoggedIn)
            apply()
        }
        return true
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean("stay", false)
    }

    fun getName(): String? = prefs.getString("username", null)

    fun logout() {
        prefs.edit().apply {
            putBoolean("stay", false)
            apply()
        }
    }
}
