package com.ianwest.rdis

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager

/** Null values mean the phone did not report that figure. */
data class BatterySnapshot(
    val levelPercent: Int?,
    val temperatureCelsius: Double?,
    val health: String,
    val chargingState: String
)

/** Reads the last battery broadcast sent by Android. Requires no permission. */
object BatteryCollector {

    fun collect(context: Context): BatterySnapshot {
        // With no receiver, this only returns the most recent battery broadcast.
        val battery = checkNotNull(
            context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        ) { "Android has not published a battery reading" }

        return BatterySnapshot(
            levelPercent = levelPercent(
                level = battery.getIntExtra(BatteryManager.EXTRA_LEVEL, -1),
                scale = battery.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
            ),
            temperatureCelsius = if (battery.hasExtra(BatteryManager.EXTRA_TEMPERATURE)) {
                // Reported in tenths of a degree.
                battery.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) / 10.0
            } else {
                null
            },
            health = describeHealth(battery.getIntExtra(BatteryManager.EXTRA_HEALTH, -1)),
            chargingState = describeCharging(
                status = battery.getIntExtra(BatteryManager.EXTRA_STATUS, -1),
                plugged = battery.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0)
            )
        )
    }

    internal fun levelPercent(level: Int, scale: Int): Int? =
        if (level < 0 || scale <= 0) null else percentOf(level.toLong(), scale.toLong())

    internal fun describeHealth(health: Int): String = when (health) {
        BatteryManager.BATTERY_HEALTH_GOOD -> "Good"
        BatteryManager.BATTERY_HEALTH_OVERHEAT -> "Overheating"
        BatteryManager.BATTERY_HEALTH_COLD -> "Too cold"
        BatteryManager.BATTERY_HEALTH_DEAD -> "Dead"
        BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE -> "Voltage too high"
        BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE -> "Unspecified fault"
        else -> "Not reported"
    }

    internal fun describeCharging(status: Int, plugged: Int): String = when (status) {
        BatteryManager.BATTERY_STATUS_CHARGING -> when (plugged) {
            BatteryManager.BATTERY_PLUGGED_AC -> "Charging (mains)"
            BatteryManager.BATTERY_PLUGGED_USB -> "Charging (USB)"
            BatteryManager.BATTERY_PLUGGED_WIRELESS -> "Charging (wireless)"
            else -> "Charging"
        }
        BatteryManager.BATTERY_STATUS_FULL -> "Full"
        BatteryManager.BATTERY_STATUS_DISCHARGING -> "On battery"
        BatteryManager.BATTERY_STATUS_NOT_CHARGING ->
            if (plugged != 0) "Plugged in, not charging" else "Not charging"
        else -> "Not reported"
    }
}
