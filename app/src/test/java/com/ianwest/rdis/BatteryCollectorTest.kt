package com.ianwest.rdis

import android.os.BatteryManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BatteryCollectorTest {

    @Test
    fun levelIsScaledToPercent() {
        assertEquals(73, BatteryCollector.levelPercent(level = 73, scale = 100))
        assertEquals(50, BatteryCollector.levelPercent(level = 100, scale = 200))
    }

    @Test
    fun missingLevelIsNotReportedAsZero() {
        assertNull(BatteryCollector.levelPercent(level = -1, scale = 100))
        assertNull(BatteryCollector.levelPercent(level = 50, scale = -1))
    }

    @Test
    fun chargingStateNamesThePowerSource() {
        assertEquals(
            "Charging (USB)",
            BatteryCollector.describeCharging(
                BatteryManager.BATTERY_STATUS_CHARGING,
                BatteryManager.BATTERY_PLUGGED_USB
            )
        )
        assertEquals(
            "On battery",
            BatteryCollector.describeCharging(BatteryManager.BATTERY_STATUS_DISCHARGING, 0)
        )
        assertEquals(
            "Plugged in, not charging",
            BatteryCollector.describeCharging(
                BatteryManager.BATTERY_STATUS_NOT_CHARGING,
                BatteryManager.BATTERY_PLUGGED_AC
            )
        )
    }

    @Test
    fun unknownValuesAreNotReported() {
        assertEquals("Not reported", BatteryCollector.describeCharging(-1, 0))
        assertEquals("Not reported", BatteryCollector.describeHealth(-1))
        assertEquals("Good", BatteryCollector.describeHealth(BatteryManager.BATTERY_HEALTH_GOOD))
    }
}
