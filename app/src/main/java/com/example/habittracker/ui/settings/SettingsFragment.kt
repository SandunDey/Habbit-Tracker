package com.example.habittracker.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.fragment.app.Fragment
import com.example.habittracker.R
import com.example.habittracker.data.PrefsStore
import com.example.habittracker.data.UserSettings

class SettingsFragment : Fragment() {
    private lateinit var prefs: PrefsStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = PrefsStore(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_settings, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val interval = view.findViewById<EditText>(R.id.input_interval)
        val enabled = view.findViewById<CheckBox>(R.id.checkbox_enabled)
        val save = view.findViewById<Button>(R.id.btn_save_settings)

        val s = prefs.getSettings()
        interval.setText(s.hydrationIntervalMinutes.toString())
        enabled.isChecked = s.notificationsEnabled

        save.setOnClickListener {
            val minutes = interval.text.toString().toIntOrNull() ?: 120
            val settings = UserSettings(hydrationIntervalMinutes = minutes, notificationsEnabled = enabled.isChecked)
            prefs.saveSettings(settings)
        }
    }
}

