package com.ianwest.rdis

import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.WorkerThread

/** A null entry means that reading failed on this device. */
data class DiagnosticReadings(
    val memory: MemorySnapshot?,
    val storage: StorageSnapshot?,
    val battery: BatterySnapshot?
)

/**
 * Diagnostic entry point.
 *
 * Each collector is an independently testable module. One failing collector
 * must not prevent the others from reporting.
 */
object DiagnosticEngine {

    private const val TAG = "DiagnosticEngine"

    fun captureDeviceSnapshot(): DeviceSnapshot {
        return DeviceSnapshot(
            manufacturer = Build.MANUFACTURER.orEmpty().ifBlank { "Unknown manufacturer" },
            model = Build.MODEL.orEmpty().ifBlank { "Unknown model" },
            androidVersion = Build.VERSION.RELEASE.orEmpty().ifBlank { "Unknown" },
            sdkInt = Build.VERSION.SDK_INT,
            securityPatch = Build.VERSION.SECURITY_PATCH.orEmpty().ifBlank { "Not reported" }
        )
    }

    @WorkerThread
    fun captureReadings(context: Context): DiagnosticReadings = DiagnosticReadings(
        memory = readOrNull("memory") { MemoryCollector.collect(context) },
        storage = readOrNull("storage") { StorageCollector.collect(context) },
        battery = readOrNull("battery") { BatteryCollector.collect(context) }
    )

    private fun <T> readOrNull(name: String, read: () -> T): T? = try {
        read()
    } catch (e: Exception) {
        Log.w(TAG, "Could not read $name", e)
        null
    }
}
