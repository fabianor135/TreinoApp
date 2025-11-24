package com.example.treinoapp

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ExerciseAdapter(
    private val context: Context,
    private val exercises: List<Exercise>
) : RecyclerView.Adapter<ExerciseAdapter.ExerciseViewHolder>() {

    class ExerciseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvExerciseName)
        val tvInfo: TextView = itemView.findViewById(R.id.tvExerciseInfo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_exercise, parent, false)
        return ExerciseViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExerciseViewHolder, position: Int) {
        val exercise = exercises[position]

        holder.tvName.text = exercise.name
        holder.tvInfo.text = "${exercise.series} séries x ${exercise.reps} reps"

        holder.itemView.setOnClickListener {
            val intent = Intent(context, ExerciseGifActivity::class.java)
            intent.putExtra("exerciseName", exercise.name)
            intent.putExtra("gifUrl", exercise.gifUrl)
            intent.putExtra("exerciseIndex", position + 1)
            intent.putExtra("exerciseTotal", exercises.size)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = exercises.size
}
