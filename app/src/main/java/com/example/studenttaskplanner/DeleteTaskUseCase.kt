package com.example.studenttaskplanner

class DeleteTaskUseCase(
    private val repository: TaskRepository
) {
    operator fun invoke(task: Task) {
        repository.deleteTask(task)
    }
}