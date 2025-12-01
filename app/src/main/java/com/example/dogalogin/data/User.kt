package com.example.dogalogin.data

data class User (
    val email: String?,
    val password: String?,
    val name: String,
    var darkMode: Boolean = false,
    val fontScale: Float = 1f
)