package com.example.studenttaskplanner

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val completeTaskUseCase: CompleteTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    val tasks = mutableStateListOf<Task>()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        tasks.clear()
        tasks.addAll(getTasksUseCase())
    }

    fun addTask(title: String, description: String): Boolean {
        val result = addTaskUseCase(title, description)
        loadTasks()
        return result
    }

    fun completeTask(task: Task) {
        completeTaskUseCase(task)
        loadTasks()
    }

    fun deleteTask(task: Task) {
        deleteTaskUseCase(task)
        loadTasks()
    }
}