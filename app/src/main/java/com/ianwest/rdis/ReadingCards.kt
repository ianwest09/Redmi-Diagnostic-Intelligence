package com.ianwest.rdis

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

private const val REFRESH_INTERVAL_MS = 5_000L

private const val READING_IN_PROGRESS = "Reading…"
private const val READING_FAILED = "This phone did not return a reading."

/** Latest readings, refreshed only while the app is on screen. Null until the first read. */
@Composable
fun rememberReadings(): DiagnosticReadings? {
    val context = LocalContext.current.applicationContext
    val lifecycleOwner = LocalLifecycleOwner.current
    val readings by produceState<DiagnosticReadings?>(initialValue = null, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                value = withContext(Dispatchers.IO) { DiagnosticEngine.captureReadings(context) }
                delay(REFRESH_INTERVAL_MS)
            }
        }
    }
    return readings
}

@Composable
fun MemoryCard(readings: DiagnosticReadings?) {
    val memory = readings?.memory
    ReadingCard(
        title = "Memory",
        isLoading = readings == null,
        barPercent = memory?.let { percentOf(it.usedBytes, it.totalBytes) },
        rows = memory?.let {
            listOf(
                "Total RAM" to formatMemory(it.totalBytes),
                "In use" to "${formatMemory(it.usedBytes)} (${percentOf(it.usedBytes, it.totalBytes)}%)",
                "Available RAM" to formatMemory(it.availableBytes),
                "Running low" to if (it.isLow) "Yes" else "No"
            )
        }
    )
}

@Composable
fun StorageCard(readings: DiagnosticReadings?) {
    val storage = readings?.storage
    ReadingCard(
        title = "Storage",
        isLoading = readings == null,
        barPercent = storage?.let { percentOf(it.usedBytes, it.totalBytes) },
        rows = storage?.let {
            listOf(
                "Total storage" to formatStorage(it.totalBytes),
                "Used, including Android" to
                    "${formatStorage(it.usedBytes)} (${percentOf(it.usedBytes, it.totalBytes)}%)",
                "Free storage" to formatStorage(it.freeBytes)
            )
        }
    )
}

@Composable
fun BatteryCard(readings: DiagnosticReadings?) {
    val battery = readings?.battery
    ReadingCard(
        title = "Battery",
        isLoading = readings == null,
        barPercent = battery?.levelPercent,
        rows = battery?.let {
            listOf(
                "Battery level" to (it.levelPercent?.let { level -> "$level%" } ?: "Not reported"),
                "Charging state" to it.chargingState,
                "Temperature" to (
                    it.temperatureCelsius?.let { celsius ->
                        String.format(Locale.getDefault(), "%.1f °C", celsius)
                    } ?: "Not reported"
                    ),
                "Health reported by phone" to it.health
            )
        }
    )
}

@Composable
private fun ReadingCard(
    title: String,
    isLoading: Boolean,
    barPercent: Int?,
    rows: List<Pair<String, String>>?
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium)

            if (rows == null) {
                Text(
                    text = if (isLoading) READING_IN_PROGRESS else READING_FAILED,
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                if (barPercent != null) {
                    LinearProgressIndicator(
                        progress = { barPercent / 100f },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                rows.forEach { (label, reading) -> ReadingRow(label, reading) }
            }
        }
    }
}

@Composable
private fun ReadingRow(label: String, reading: String) {
    // Merged so screen readers announce the label with its value.
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {},
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = reading,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.End
        )
    }
}
