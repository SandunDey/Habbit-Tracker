package com.example.habittracker.data

data class Habit(
    val id: String,
    val title: String,
    val description: String? = null,
    val isDaily: Boolean = true
)

data class HabitCompletion(
    val habitId: String,
    val dateKey: String
)

