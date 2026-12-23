package com.ianwest.rdis

import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Test

class FormattingTest {

    @Test
    fun memoryUsesMultiplesOf1024() {
        assertEquals("8.0 GB", formatMemory(8L * 1024 * 1024 * 1024, Locale.US))
        assertEquals("512.0 MB", formatMemory(512L * 1024 * 1024, Locale.US))
    }

    @Test
    fun storageUsesMultiplesOf1000() {
        assertEquals("128.0 GB", formatStorage(128_000_000_000, Locale.US))
        assertEquals("1.0 TB", formatStorage(1_000_000_000_000, Locale.US))
    }

    @Test
    fun smallValuesStayInBytes() {
        assertEquals("0 B", formatStorage(0, Locale.US))
        assertEquals("999 B", formatStorage(999, Locale.US))
    }

    @Test
    fun percentStaysInRange() {
        assertEquals(25, percentOf(1, 4))
        assertEquals(100, percentOf(5, 4))
        assertEquals(0, percentOf(-1, 4))
        assertEquals(0, percentOf(1, 0))
    }

    @Test
    fun usedSpaceIsNeverNegative() {
        assertEquals(0L, StorageSnapshot(totalBytes = 10, freeBytes = 12).usedBytes)
        assertEquals(0L, MemorySnapshot(totalBytes = 10, availableBytes = 12, isLow = false).usedBytes)
    }
}
