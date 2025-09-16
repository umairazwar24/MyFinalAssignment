package com.example.myfinalassignment

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        // Get data from intent
        val exerciseName = intent.getStringExtra("exerciseName")
        val muscleGroup = intent.getStringExtra("muscleGroup")
        val equipment = intent.getStringExtra("equipment")
        val difficulty = intent.getStringExtra("difficulty")
        val caloriesBurnedPerHour = intent.getIntExtra("caloriesBurnedPerHour", 0)
        val description = intent.getStringExtra("description")

        // Bind views
        val tvName: TextView = findViewById(R.id.tvExerciseName)
        val tvMuscle: TextView = findViewById(R.id.tvMuscleGroup)
        val tvEquipment: TextView = findViewById(R.id.tvEquipment)
        val tvDifficulty: TextView = findViewById(R.id.tvDifficulty)
        val tvCalories: TextView = findViewById(R.id.tvCalories)
        val tvDescription: TextView = findViewById(R.id.tvDescription)

        // Set values
        tvName.text = exerciseName
        tvMuscle.text = "Muscle Group: $muscleGroup"
        tvEquipment.text = "Equipment: $equipment"
        tvDifficulty.text = "Difficulty: $difficulty"
        tvCalories.text = "Calories Burned/Hour: $caloriesBurnedPerHour"
        tvDescription.text = description
    }
}
