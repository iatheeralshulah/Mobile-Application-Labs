package com.example.studyplanner


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PlannerHomeRoute()
            }
        }
    }
}

data class PlannerUiState(
    val greeting: String = "Welcome to Study Planner",
    val totalTasks: Int = 7,
    val doneTasks: Int = 0
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineSmall
        )

        Text("${uiState.doneTasks} of ${uiState.totalTasks} done")

        Button(
            onClick = onMarkDone,
            enabled = uiState.doneTasks < uiState.totalTasks
        ) {
            Text("Mark task done")
        }
    }
}

@Composable
fun PlannerHomeRoute() {
    var uiState by remember {
        mutableStateOf(PlannerUiState())
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkDone = {
            uiState = uiState.copy(
                doneTasks = uiState.doneTasks + 1
            )
        }
    )
}

@Preview(showBackground = true, name = "Nothing done")
@Composable
private fun EmptyPlannerPreview() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(doneTasks = 0),
            onMarkDone = {}
        )
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun CompletedPlannerPreview() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(doneTasks = 7),
            onMarkDone = {}
        )
    }
}
