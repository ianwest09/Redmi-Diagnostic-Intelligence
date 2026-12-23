package com.ianwest.rdis

import android.os.Build

/**
 * Initial diagnostic entry point.
 *
 * This release deliberately collects only basic device properties.
 * Additional collectors will be added as independently testable modules.
 */
object DiagnosticEngine {

    fun captureDeviceSnapshot(): DeviceSnapshot {
        return DeviceSnapshot(
            manufacturer = Build.MANUFACTURER.orEmpty().ifBlank { "Unknown manufacturer" },
            model = Build.MODEL.orEmpty().ifBlank { "Unknown model" },
            androidVersion = Build.VERSION.RELEASE.orEmpty().ifBlank { "Unknown" },
            sdkInt = Build.VERSION.SDK_INT,
            securityPatch = Build.VERSION.SECURITY_PATCH.orEmpty().ifBlank { "Not reported" }
        )
    }
}
