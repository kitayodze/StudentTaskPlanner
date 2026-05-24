package com.example.studenttaskplanner

class InMemoryTaskRepository : TaskRepository {

    private val tasks = mutableListOf(
        Task(
            id = 1,
            title = "Prepare Android project",
            description = "Finish Advanced Android final project",
            category = "Study",
            isCompleted = false
        ),
        Task(
            id = 2,
            title = "Read Clean Architecture",
            description = "Learn UI, domain, and data layers",
            category = "Exam",
            isCompleted = true
        ),
        Task(
            id = 3,
            title = "Prepare for defense",
            description = "Learn how to explain the project",
            category = "Personal",
            isCompleted = false
        )
    )

    override fun getTasks(): List<Task> {
        return tasks
    }

    override fun addTask(title: String, description: String) {
        if (title.isNotBlank() && description.isNotBlank()) {
            tasks.add(
                Task(
                    id = tasks.size + 1,
                    title = title,
                    description = description,
                    category = "Study",
                    isCompleted = false
                )
            )
        }
    }

    override fun completeTask(task: Task) {
        val index = tasks.indexOf(task)

        if (index != -1) {
            tasks[index] = task.copy(isCompleted = true)
        }
    }

    override fun deleteTask(task: Task) {
        tasks.remove(task)
    }
}