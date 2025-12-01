package com.example.dogalogin.data

import android.content.Context


object UserRepository {
    fun saveUser(context: Context, user: User){
        val prefs = context.getSharedPreferences("user_data", Context.MODE_PRIVATE)
        prefs.edit().apply{
            putString("email", user.email)
            putString("password", user.password)
            putString("name", user.name)
            putBoolean("darkMode", user.darkMode)
            putFloat("fontScale", user.fontScale)
            apply()
        }
    }

    fun loadUser(context: Context): User?{
        val prefs = context.getSharedPreferences("user_data", Context.MODE_PRIVATE)
        val email = prefs.getString("email", null)
        val password = prefs.getString("password", null)
        val name = prefs.getString("name", null)
        val darkMode = prefs.getBoolean("darkMode", false)
        val fontScale = prefs.getFloat("fontScale", 1f)

        if(email == null || password == null || name == null) return null
        return User(email, password, name, darkMode, fontScale)
    }

    fun setRememberMe(context: Context, remember: Boolean) {
        val prefs = context.getSharedPreferences("user_data", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("remember", remember).apply()
    }

    fun isRemembered(context: Context): Boolean {
        val prefs = context.getSharedPreferences("user_data", Context.MODE_PRIVATE)
        return prefs.getBoolean("remember", false)
    }
}