package com.example.studenttaskplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.studenttaskplanner.ui.theme.StudentTaskPlannerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val deepLinkTaskId = intent?.data?.lastPathSegment?.toIntOrNull()

        setContent {
            StudentTaskPlannerTheme {
                TaskListScreen(
                    deepLinkTaskId = deepLinkTaskId
                )
            }
        }
    }
}