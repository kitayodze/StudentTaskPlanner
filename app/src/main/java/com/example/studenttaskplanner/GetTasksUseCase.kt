package com.example.studenttaskplanner

class GetTasksUseCase(
    private val repository: TaskRepository
) {
    operator fun invoke(): List<Task> {
        return repository.getTasks()
    }
}