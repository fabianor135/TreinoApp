package com.example.treinoapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MuscleGroupAdapter(
    private val items: List<MuscleGroup>,
    private val onClick: (MuscleGroup) -> Unit
) : RecyclerView.Adapter<MuscleGroupAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvGroupName)
        val tvSubtitle: TextView = view.findViewById(R.id.tvGroupSubtitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_muscle_group, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val group = items[position]
        holder.tvName.text = group.name
        holder.tvSubtitle.text = "${group.exercises.size} exercícios"

        holder.itemView.setOnClickListener {
            onClick(group)
        }
    }
}
