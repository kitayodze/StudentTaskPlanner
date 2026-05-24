package com.example.studenttaskplanner

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskItem(
    task: Task,
    onCompleteClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = task.title,
                style = MaterialTheme.typography.titleMedium
            )

            Text(text = task.description)

            Text(text = "Category: ${task.category}")

            Text(text = "Completed: ${task.isCompleted}")

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onCompleteClick
            ) {
                Text("Complete")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onDeleteClick
            ) {
                Text("Delete")
            }
        }
    }
}