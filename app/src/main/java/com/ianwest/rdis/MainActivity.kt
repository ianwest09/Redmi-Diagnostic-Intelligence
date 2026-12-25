package com.ianwest.rdis

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // The app only has a light theme, so always request dark system bar icons.
        val lightBars = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = lightBars, navigationBarStyle = lightBars)
        super.onCreate(savedInstanceState)

        val snapshot = DiagnosticEngine.captureDeviceSnapshot()

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DiagnosticDashboard(
                        deviceName = "${snapshot.manufacturer} ${snapshot.model}",
                        androidVersion = "Android ${snapshot.androidVersion} (API ${snapshot.sdkInt})",
                        securityPatch = snapshot.securityPatch
                    )
                }
            }
        }
    }
}

@Composable
private fun DiagnosticDashboard(
    deviceName: String,
    androidVersion: String,
    securityPatch: String
) {
    var completedTaskIds by remember { mutableStateOf<Set<String>>(emptySet()) }

    val modules = remember {
        listOf(
            "Device intelligence" to "Basic device information available",
            "Memory diagnostics" to "Planned — not implemented",
            "Application diagnostics" to "Planned — permission model required",
            "Process diagnostics" to "Restricted by Android; assessment pending",
            "Storage diagnostics" to "Planned — not implemented",
            "Battery diagnostics" to "Planned — not implemented",
            "System diagnostics" to "Planned — not implemented",
            "Network diagnostics" to "Planned — not implemented"
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp)
            ) {
                Text(
                    text = "Redmi Diagnostic",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Diagnostic Intelligence System",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("DEVICE", style = MaterialTheme.typography.labelMedium)
                    Text(deviceName, style = MaterialTheme.typography.titleLarge)
                    Text(androidVersion, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        text = "Security patch: $securityPatch",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        item {
            TodayPlanCard(
                completedTaskIds = completedTaskIds,
                onToggleTask = { taskId, done ->
                    completedTaskIds =
                        if (done) completedTaskIds + taskId else completedTaskIds - taskId
                }
            )
        }

        item {
            Text(
                text = "Diagnostic modules",
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(modules) { module ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(module.first, style = MaterialTheme.typography.titleMedium)
                    Text(module.second, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        item {
            Text(
                text = "Foundation release ${BuildConfig.VERSION_NAME} • Diagnostic modules are being built in stages.",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun TodayPlanCard(
    completedTaskIds: Set<String>,
    onToggleTask: (String, Boolean) -> Unit
) {
    val doneCount = TodayPlan.tasks.count { it.id in completedTaskIds }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Today",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "Christmas lunch — tasks moved from yesterday",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "$doneCount of ${TodayPlan.tasks.size} done · Air fryer timings applied",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            PlanPhase.entries.forEach { phase ->
                val phaseTasks = TodayPlan.tasksFor(phase)

                Text(
                    text = phase.heading,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 12.dp, bottom = 2.dp)
                )
                Text(
                    text = phase.caption,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                phaseTasks.forEachIndexed { index, task ->
                    PlanTaskRow(
                        task = task,
                        checked = task.id in completedTaskIds,
                        onToggle = { done -> onToggleTask(task.id, done) }
                    )
                    if (index < phaseTasks.lastIndex) {
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}

@Composable
private fun PlanTaskRow(
    task: PlanTask,
    checked: Boolean,
    onToggle: (Boolean) -> Unit
) {
    val detailText =
        if (task.previousDurationMinutes != null) {
            "${task.detail} Was ${task.previousDurationMinutes} min yesterday."
        } else {
            task.detail
        }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .width(64.dp)
                    .background(
                        color = androidx.compose.ui.graphics.Color(0xFF1E4D36),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = task.durationLabel ?: "${task.durationMinutes} min",
                    color = androidx.compose.ui.graphics.Color.White,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = task.title,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = if (checked) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None
            )
            Checkbox(
                checked = checked,
                onCheckedChange = onToggle
            )
        }
        Text(
            text = task.category,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 6.dp)
        )
        Text(
            text = detailText,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
