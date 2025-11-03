package com.example.aprendeapp.ui.utils

object Validation {
    fun isValidPassword(password: String): Boolean {
        val regex = Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#\$%^&*])[A-Za-z\\d!@#\$%^&*]{8,}\$")
        return regex.matches(password)
    }
}
