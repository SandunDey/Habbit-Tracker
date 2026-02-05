package com.example.habittracker.ui.mood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.habittracker.R
import com.example.habittracker.data.MoodEntry
import com.example.habittracker.data.PrefsStore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MoodListAdapter(private val prefs: PrefsStore) : RecyclerView.Adapter<MoodListAdapter.VH>() {
    private var items: MutableList<MoodEntry> = prefs.getMoods()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_mood, parent, false)
        return VH(v)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val time = SimpleDateFormat("MMM d, HH:mm", Locale.getDefault()).format(Date(item.timestamp))
        holder.emoji.text = item.emoji
        holder.time.text = time
        holder.note.text = item.note ?: ""
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val emoji: TextView = v.findViewById(R.id.emoji)
        val time: TextView = v.findViewById(R.id.time)
        val note: TextView = v.findViewById(R.id.note)
    }
}

