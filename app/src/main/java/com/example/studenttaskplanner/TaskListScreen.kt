package com.example.studenttaskplanner

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun TaskListScreen(
    deepLinkTaskId: Int? = null,
    viewModel: TaskViewModel = hiltViewModel()
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Student Task Planner",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Max tasks in this version: ${BuildConfig.MAX_TASKS}",
            style = MaterialTheme.typography.bodyMedium
        )

        if (deepLinkTaskId != null) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Opened from deeplink. Task ID: $deepLinkTaskId",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Task title") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Task description") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val isAdded = viewModel.addTask(
                    title = title,
                    description = description
                )

                if (isAdded) {
                    title = ""
                    description = ""
                    errorMessage = ""
                } else {
                    errorMessage = "Task limit reached in this version"
                }
            }
        ) {
            Text("Add Task")
        }

        if (errorMessage.isNotBlank()) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        viewModel.tasks.forEach { task ->
            TaskItem(
                task = task,
                onCompleteClick = {
                    viewModel.completeTask(task)
                },
                onDeleteClick = {
                    viewModel.deleteTask(task)
                }
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}