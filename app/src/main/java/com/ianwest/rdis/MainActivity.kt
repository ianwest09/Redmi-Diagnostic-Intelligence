package com.ianwest.rdis

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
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
