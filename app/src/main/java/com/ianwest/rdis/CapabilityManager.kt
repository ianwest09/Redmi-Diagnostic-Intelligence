package com.ianwest.rdis

enum class CapabilityStatus(val label: String) {
    AVAILABLE("Available"),
    AWAITING_DEVICE_CHECK("Built, not yet checked on a real phone"),
    REQUIRES_PERMISSION("Needs permission"),
    REQUIRES_SHIZUKU("Needs Shizuku"),
    REQUIRES_ROOT("Needs root"),
    UNAVAILABLE("Not available"),
    NOT_IMPLEMENTED("Planned")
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
 * implemented and verified on a real device. Until then, an implemented
 * collector is reported as AWAITING_DEVICE_CHECK.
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
            status = CapabilityStatus.AWAITING_DEVICE_CHECK,
            explanation = "Reads total and available RAM."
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
            status = CapabilityStatus.AWAITING_DEVICE_CHECK,
            explanation = "Reads total and free internal storage."
        ),
        DiagnosticCapability(
            id = "battery",
            name = "Battery diagnostics",
            status = CapabilityStatus.AWAITING_DEVICE_CHECK,
            explanation = "Reads level, temperature, health and charging state."
        ),
        DiagnosticCapability(
            id = "system",
            name = "System diagnostics",
            status = CapabilityStatus.NOT_IMPLEMENTED,
            explanation = "Collector has not yet been implemented."
        ),
        DiagnosticCapability(
            id = "network",
            name = "Network diagnostics",
            status = CapabilityStatus.NOT_IMPLEMENTED,
            explanation = "Collector has not yet been implemented."
        )
    )
}
