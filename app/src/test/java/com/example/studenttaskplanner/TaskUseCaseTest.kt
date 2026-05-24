package com.example.studenttaskplanner

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskUseCaseTest {

    @Test
    fun addTaskUseCase_addsNewTask() {
        val repository = InMemoryTaskRepository()
        val addTaskUseCase = AddTaskUseCase(repository)

        val beforeSize = repository.getTasks().size

        addTaskUseCase(
            title = "Test task",
            description = "Test description"
        )

        val afterSize = repository.getTasks().size

        assertEquals(beforeSize + 1, afterSize)
    }

    @Test
    fun completeTaskUseCase_marksTaskAsCompleted() {
        val repository = InMemoryTaskRepository()
        val completeTaskUseCase = CompleteTaskUseCase(repository)

        val task = repository.getTasks().first()

        completeTaskUseCase(task)

        val completedTask = repository.getTasks().first()

        assertTrue(completedTask.isCompleted)
    }

    @Test
    fun deleteTaskUseCase_deletesTask() {
        val repository = InMemoryTaskRepository()
        val deleteTaskUseCase = DeleteTaskUseCase(repository)

        val task = repository.getTasks().first()
        val beforeSize = repository.getTasks().size

        deleteTaskUseCase(task)

        val afterSize = repository.getTasks().size

        assertEquals(beforeSize - 1, afterSize)
    }
}