package com.example.habittracker.data

data class MoodEntry(
    val id: String,
    val timestamp: Long,
    val emoji: String,
    val note: String? = null
)

