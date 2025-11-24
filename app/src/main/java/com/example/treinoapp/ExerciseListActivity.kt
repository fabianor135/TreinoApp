package com.example.treinoapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExerciseListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise_list)

        val titleView = findViewById<TextView>(R.id.tvTitle)
        val recyclerView = findViewById<RecyclerView>(R.id.rvExercises)

        val groupName = intent.getStringExtra("groupName") ?: "Exercícios"
        titleView.text = groupName

        val rawExercises = intent.getStringArrayExtra("exercises") ?: emptyArray()

        val exercises = rawExercises.map { line ->
            val parts = line.split(";")
            Exercise(
                name   = parts.getOrNull(0) ?: "",
                series = parts.getOrNull(1)?.toIntOrNull() ?: 0,
                reps   = parts.getOrNull(2) ?: "",
                gifUrl = parts.getOrNull(3) ?: ""   // sempre string, nunca null
            )
        }

        // Layout vertical da lista
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Aqui entra o adapter NOVO, com context + lista
        recyclerView.adapter = ExerciseAdapter(this, exercises)
    }
}
