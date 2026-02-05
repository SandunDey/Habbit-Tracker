package com.example.habittracker.data

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class PrefsStore(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("habit_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun generateId(): String = UUID.randomUUID().toString()

    fun todayKey(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date())
    }

    // Habits
    fun getHabits(): MutableList<Habit> {
        val json = prefs.getString("habits", null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<Habit>>() {}.type
        return gson.fromJson(json, type)
    }

    fun saveHabits(habits: List<Habit>) {
        prefs.edit().putString("habits", gson.toJson(habits)).apply()
    }

    fun addHabit(title: String, description: String?): Habit {
        val list = getHabits()
        val habit = Habit(id = generateId(), title = title, description = description)
        list.add(habit)
        saveHabits(list)
        return habit
    }

    fun updateHabit(updated: Habit) {
        val list = getHabits()
        val index = list.indexOfFirst { it.id == updated.id }
        if (index >= 0) {
            list[index] = updated
            saveHabits(list)
        }
    }

    fun deleteHabit(id: String) {
        val list = getHabits()
        val newList = list.filter { it.id != id }
        saveHabits(newList)
        // also remove completions for this habit
        val completions = getCompletions()
        val filtered = completions.filter { it.habitId != id }
        saveCompletions(filtered)
    }

    // Completions
    fun getCompletions(): MutableList<HabitCompletion> {
        val json = prefs.getString("completions", null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<HabitCompletion>>() {}.type
        return gson.fromJson(json, type)
    }

    fun saveCompletions(items: List<HabitCompletion>) {
        prefs.edit().putString("completions", gson.toJson(items)).apply()
    }

    fun toggleCompletion(habitId: String, dateKey: String = todayKey()) {
        val list = getCompletions()
        val existingIndex = list.indexOfFirst { it.habitId == habitId && it.dateKey == dateKey }
        if (existingIndex >= 0) {
            list.removeAt(existingIndex)
        } else {
            list.add(HabitCompletion(habitId, dateKey))
        }
        saveCompletions(list)
    }

    fun dailyProgress(dateKey: String = todayKey()): Pair<Int, Int> {
        val habits = getHabits()
        val completions = getCompletions().filter { it.dateKey == dateKey }
        val total = habits.size
        val done = completions.count { c -> habits.any { it.id == c.habitId } }
        return done to total
    }

    // Mood
    fun getMoods(): MutableList<MoodEntry> {
        val json = prefs.getString("moods", null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<MoodEntry>>() {}.type
        return gson.fromJson(json, type)
    }

    fun saveMoods(items: List<MoodEntry>) {
        prefs.edit().putString("moods", gson.toJson(items)).apply()
    }

    fun addMood(emoji: String, note: String?): MoodEntry {
        val list = getMoods()
        val entry = MoodEntry(id = generateId(), timestamp = System.currentTimeMillis(), emoji = emoji, note = note)
        list.add(0, entry)
        saveMoods(list)
        return entry
    }

    // Settings
    fun getSettings(): UserSettings {
        val json = prefs.getString("settings", null) ?: return UserSettings()
        return gson.fromJson(json, UserSettings::class.java)
    }

    fun saveSettings(settings: UserSettings) {
        prefs.edit().putString("settings", gson.toJson(settings)).apply()
    }
}

