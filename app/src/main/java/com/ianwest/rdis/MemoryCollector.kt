package com.ianwest.rdis

import android.app.ActivityManager
import android.content.Context

data class MemorySnapshot(
    val totalBytes: Long,
    val availableBytes: Long,
    val isLow: Boolean
) {
    val usedBytes: Long get() = (totalBytes - availableBytes).coerceAtLeast(0)
}

/** Reads system-wide RAM figures. Requires no permission. */
object MemoryCollector {

    fun collect(context: Context): MemorySnapshot {
        val info = ActivityManager.MemoryInfo()
        context.getSystemService(ActivityManager::class.java).getMemoryInfo(info)
        return MemorySnapshot(
            totalBytes = info.totalMem,
            availableBytes = info.availMem,
            isLow = info.lowMemory
        )
    }
}
