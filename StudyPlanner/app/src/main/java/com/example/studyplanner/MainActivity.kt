package com.example.studyplanner


import android.os.Bundle
import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import androidx.navigation.toRoute
import com.example.studyplanner.navigation.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                StudyPlannerApp()
            }
        }
    }
}

data class PlannerUiState(
    val greeting: String = "Welcome to Study Planner",
    val totalTasks: Int = 3,
    val doneTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkDone: () -> Unit,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize()
            .safeDrawingPadding().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.greeting)
        Text("${uiState.doneTasks} of ${uiState.totalTasks} done")

        Button(
            onClick = onMarkDone,
            enabled = uiState.doneTasks < uiState.totalTasks
        ) {
            Text("Mark task done")
        }

        uiState.tasks.forEach { title ->
            Button(onClick = { onTaskClick(title) }) {
                Text(title)
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(onTaskClick: (String) -> Unit) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                tasks = listOf(
                    "Lab 5 report",
                    "Review lecture",
                    "Study for quiz"
                )
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkDone = {
            uiState = uiState.copy(
                doneTasks = uiState.doneTasks + 1
            )
        },
        onTaskClick = onTaskClick
    )
}

data class TaskDetailUiState(
    val title: String = ""
)

@Composable
fun TaskDetailScreen(
    uiState: TaskDetailUiState,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize()
            .safeDrawingPadding().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            uiState.title,
            style = MaterialTheme.typography.headlineSmall
        )

        Button(onClick = onShareClick) {
            Text("Share")
        }

        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}

@Composable
fun TaskDetailRoute(
    title: String,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    TaskDetailScreen(
        uiState = TaskDetailUiState(title),
        onShareClick = {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Today I'm studying: $title"
                )
            }
            context.startActivity(
                Intent.createChooser(intent, "Share via")
            )
        },
        onBackClick = onBackClick
    )
}

@Composable
fun StudyPlannerApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PlannerHome
    ) {
        composable<PlannerHome> {
            PlannerHomeRoute(
                onTaskClick = { title ->
                    navController.navigate(TaskDetail(title))
                }
            )
        }

        composable<TaskDetail> { entry ->
            val detail = entry.toRoute<TaskDetail>()

            TaskDetailRoute(
                title = detail.title,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    MaterialTheme {
        PlannerHomeScreen(
            PlannerUiState(),
            {},
            {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CompletedHomePreview() {
    MaterialTheme {
        PlannerHomeScreen(
            PlannerUiState(doneTasks = 3),
            {},
            {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DetailPreviewOne() {
    MaterialTheme {
        TaskDetailScreen(
            TaskDetailUiState("Lab 5 report"),
            {},
            {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DetailPreviewTwo() {
    MaterialTheme {
        TaskDetailScreen(
            TaskDetailUiState("Review lecture"),
            {},
            {}
        )
    }
}

