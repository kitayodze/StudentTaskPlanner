package com.example.studenttaskplanner

class CompleteTaskUseCase(
    private val repository: TaskRepository
) {
    operator fun invoke(task: Task) {
        repository.completeTask(task)
    }
}