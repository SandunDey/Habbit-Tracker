package com.example.habittracker.ui.habits

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.habittracker.R
import com.example.habittracker.data.PrefsStore
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HabitsFragment : Fragment() {
    private lateinit var prefs: PrefsStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = PrefsStore(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_habits, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recycler = view.findViewById<RecyclerView>(R.id.recycler)
        val progress = view.findViewById<ProgressBar>(R.id.progress)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = HabitsListAdapter(prefs)
        updateProgress(progress)
        view.findViewById<FloatingActionButton>(R.id.fab_add).setOnClickListener {
            (recycler.adapter as? HabitsListAdapter)?.addNew(it)
        }
    }

    override fun onResume() {
        super.onResume()
        view?.findViewById<ProgressBar>(R.id.progress)?.let { updateProgress(it) }
        view?.findViewById<RecyclerView>(R.id.recycler)?.adapter?.notifyDataSetChanged()
    }

    private fun updateProgress(progressBar: ProgressBar) {
        val (done, total) = prefs.dailyProgress()
        val pct = if (total == 0) 0 else (done * 100 / total)
        progressBar.progress = pct
    }
}

