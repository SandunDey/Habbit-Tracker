package com.example.habittracker.ui.mood

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.habittracker.R
import com.example.habittracker.data.PrefsStore

class MoodFragment : Fragment() {
    private lateinit var prefs: PrefsStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = PrefsStore(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_mood, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val spinner = view.findViewById<Spinner>(R.id.emoji_spinner)
        val note = view.findViewById<EditText>(R.id.input_note)
        val btn = view.findViewById<Button>(R.id.btn_add_mood)
        val recycler = view.findViewById<RecyclerView>(R.id.recycler_moods)

        val emojis = listOf("😀","🙂","😐","🙁","😢","😡","😴","🤒","🤩","😎")
        spinner.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, emojis)

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = MoodListAdapter(prefs)

        btn.setOnClickListener {
            val selected = spinner.selectedItem.toString()
            val n = note.text.toString().trim().ifEmpty { null }
            prefs.addMood(selected, n)
            recycler.adapter?.notifyDataSetChanged()
            note.text?.clear()
        }
    }
}

