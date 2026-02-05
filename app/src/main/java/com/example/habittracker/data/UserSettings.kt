package com.example.habittracker.data

data class UserSettings(
    val hydrationIntervalMinutes: Int = 120,
    val notificationsEnabled: Boolean = true
)

