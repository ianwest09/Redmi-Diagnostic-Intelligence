package com.ianwest.rdis

import java.util.Locale

private val BYTE_UNITS = listOf("B", "KB", "MB", "GB", "TB")

/** RAM is sold in multiples of 1024. */
fun formatMemory(bytes: Long, locale: Locale = Locale.getDefault()): String =
    formatBytes(bytes, base = 1024, locale = locale)

/** Storage is sold in multiples of 1000. */
fun formatStorage(bytes: Long, locale: Locale = Locale.getDefault()): String =
    formatBytes(bytes, base = 1000, locale = locale)

/** Whole percentage from 0 to 100, or 0 when [whole] is not positive. */
fun percentOf(part: Long, whole: Long): Int =
    if (whole <= 0) 0 else (part * 100.0 / whole).toInt().coerceIn(0, 100)

private fun formatBytes(bytes: Long, base: Int, locale: Locale): String {
    var value = bytes.toDouble()
    var unit = 0
    while (value >= base && unit < BYTE_UNITS.lastIndex) {
        value /= base
        unit++
    }
    return if (unit == 0) "$bytes B" else String.format(locale, "%.1f %s", value, BYTE_UNITS[unit])
}
