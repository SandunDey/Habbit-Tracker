package com.example.habittracker.ui.habits

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.habittracker.R
import com.example.habittracker.data.Habit
import com.example.habittracker.data.PrefsStore

class HabitsListAdapter(private val prefs: PrefsStore) : RecyclerView.Adapter<HabitsListAdapter.VH>() {
    private var items: MutableList<Habit> = prefs.getHabits()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_habit, parent, false)
        return VH(v)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.title.text = item.title
        holder.itemView.setOnClickListener {
            prefs.toggleCompletion(item.id)
            notifyDataSetChanged()
        }
        holder.btnEdit.setOnClickListener { showEditDialog(holder.itemView, item) }
        holder.btnDelete.setOnClickListener {
            prefs.deleteHabit(item.id)
            items = prefs.getHabits()
            notifyDataSetChanged()
        }
    }

    private fun showEditDialog(view: View, item: Habit?) {
        val ctx = view.context
        val content = LayoutInflater.from(ctx).inflate(R.layout.dialog_edit_habit, null)
        val title = content.findViewById<EditText>(R.id.input_title)
        val desc = content.findViewById<EditText>(R.id.input_desc)
        title.setText(item?.title ?: "")
        desc.setText(item?.description ?: "")
        AlertDialog.Builder(ctx)
            .setTitle(if (item == null) R.string.add_habit else R.string.edit_habit)
            .setView(content)
            .setPositiveButton(R.string.save) { d, _ ->
                val t = title.text.toString().trim()
                val ds = desc.text.toString().trim().ifEmpty { null }
                if (item == null) {
                    prefs.addHabit(t, ds)
                } else {
                    prefs.updateHabit(item.copy(title = t, description = ds))
                }
                items = prefs.getHabits()
                notifyDataSetChanged()
                d.dismiss()
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    fun addNew(view: View) {
        showEditDialog(view, null)
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val title: TextView = v.findViewById(R.id.title)
        val btnEdit: ImageButton = v.findViewById(R.id.btn_edit)
        val btnDelete: ImageButton = v.findViewById(R.id.btn_delete)
    }
}

