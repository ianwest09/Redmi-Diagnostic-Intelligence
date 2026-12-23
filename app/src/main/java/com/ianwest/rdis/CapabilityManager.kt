package com.ianwest.rdis

enum class CapabilityStatus {
    AVAILABLE,
    REQUIRES_PERMISSION,
    REQUIRES_SHIZUKU,
    REQUIRES_ROOT,
    UNAVAILABLE,
    NOT_IMPLEMENTED
}

data class DiagnosticCapability(
    val id: String,
    val name: String,
    val status: CapabilityStatus,
    val explanation: String
)

/**
 * Central registry for capability reporting.
 *
 * A capability must not be marked AVAILABLE until its collector has been
 * implemented and verified on a real device.
 */
object CapabilityManager {

    fun currentCapabilities(): List<DiagnosticCapability> = listOf(
        DiagnosticCapability(
            id = "device_info",
            name = "Basic device information",
            status = CapabilityStatus.AVAILABLE,
            explanation = "Reads public Android Build properties."
        ),
        DiagnosticCapability(
            id = "memory",
            name = "Memory diagnostics",
            status = CapabilityStatus.NOT_IMPLEMENTED,
            explanation = "Collector has not yet been implemented."
        ),
        DiagnosticCapability(
            id = "app_usage",
            name = "Application usage statistics",
            status = CapabilityStatus.REQUIRES_PERMISSION,
            explanation = "Requires user-granted Usage Access and an implemented collector."
        ),
        DiagnosticCapability(
            id = "process_detail",
            name = "Detailed process diagnostics",
            status = CapabilityStatus.UNAVAILABLE,
            explanation = "Ordinary applications are restricted from unrestricted process inspection."
        ),
        DiagnosticCapability(
            id = "storage",
            name = "Storage diagnostics",
            status = CapabilityStatus.NOT_IMPLEMENTED,
            explanation = "Collector has not yet been implemented."
        ),
        DiagnosticCapability(
            id = "battery",
            name = "Battery diagnostics",
            status = CapabilityStatus.NOT_IMPLEMENTED,
            explanation = "Collector has not yet been implemented."
        )
    )
}
