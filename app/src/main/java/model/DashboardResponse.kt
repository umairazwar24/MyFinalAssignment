package com.example.myfinalassignment.model

data class DashboardResponse(
    val exerciseName: String,
    val muscleGroup: String,
    val equipment: String,
    val difficulty: String,
    val caloriesBurnedPerHour: Int,
    val description: String
)
