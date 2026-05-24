package com.example.studenttaskplanner

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val isCompleted: Boolean
)