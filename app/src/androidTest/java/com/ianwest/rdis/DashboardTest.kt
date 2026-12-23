package com.ianwest.rdis

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Runs on a device or emulator against real Android services. */
@RunWith(AndroidJUnit4::class)
class DashboardTest {

    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun dashboardShowsEveryReading() {
        compose.waitUntil(timeoutMillis = 15_000) {
            compose.onAllNodesWithText("Total RAM").fetchSemanticsNodes().isNotEmpty()
        }

        listOf(
            "Total RAM",
            "Total storage",
            "Battery level",
            "Temperature",
            "Network diagnostics"
        ).forEach { text ->
            compose.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(text))
            compose.onNode(hasText(text)).assertIsDisplayed()
        }
    }

    @Test
    fun collectorsReturnPlausibleValues() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val readings = DiagnosticEngine.captureReadings(context)

        val memory = checkNotNull(readings.memory) { "No memory reading" }
        assertTrue("$memory", memory.availableBytes in 1 until memory.totalBytes)

        val storage = checkNotNull(readings.storage) { "No storage reading" }
        assertTrue("$storage", storage.freeBytes in 1 until storage.totalBytes)

        val battery = checkNotNull(readings.battery) { "No battery reading" }
        assertTrue("$battery", battery.levelPercent in 0..100)
        assertNotNull("$battery", battery.temperatureCelsius)
    }
}
