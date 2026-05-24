package com.example.studenttaskplanner

interface TaskRepository {
    fun getTasks(): List<Task>

    fun addTask(title: String, description: String)

    fun completeTask(task: Task)

    fun deleteTask(task: Task)
}