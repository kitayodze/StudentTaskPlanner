package com.example.studenttaskplanner

class AddTaskUseCase(
    private val repository: TaskRepository
) {
    operator fun invoke(title: String, description: String): Boolean {
        if (repository.getTasks().size >= BuildConfig.MAX_TASKS) {
            return false
        }

        repository.addTask(title, description)
        return true
    }
}