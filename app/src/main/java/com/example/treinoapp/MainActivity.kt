package com.example.treinoapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.rvMuscleGroups)
        val groups = MockData.getMuscleGroups()

        rv.adapter = MuscleGroupAdapter(groups) { selectedGroup ->
            val intent = Intent(this, ExerciseListActivity::class.java)

            intent.putExtra("groupName", selectedGroup.name)

            val asStrings = selectedGroup.exercises.map { ex ->
                // nome;series;reps;gifUrl
                "${ex.name};${ex.series};${ex.reps};${ex.gifUrl ?: ""}"
            }.toTypedArray()

            intent.putExtra("exercises", asStrings)

            startActivity(intent)
        }
    }
}
