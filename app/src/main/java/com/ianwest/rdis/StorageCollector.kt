package com.ianwest.rdis

import android.app.usage.StorageStatsManager
import android.content.Context
import android.os.storage.StorageManager
import androidx.annotation.WorkerThread

data class StorageSnapshot(
    val totalBytes: Long,
    val freeBytes: Long
) {
    /** Includes Android itself, because [totalBytes] is the advertised size. */
    val usedBytes: Long get() = (totalBytes - freeBytes).coerceAtLeast(0)
}

/** Reads internal storage figures. Requires no permission. */
object StorageCollector {

    @WorkerThread
    fun collect(context: Context): StorageSnapshot {
        val stats = context.getSystemService(StorageStatsManager::class.java)
        return StorageSnapshot(
            totalBytes = stats.getTotalBytes(StorageManager.UUID_DEFAULT),
            freeBytes = stats.getFreeBytes(StorageManager.UUID_DEFAULT)
        )
    }
}
