package com.example

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertWidthIsAtLeast
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.test.core.app.ApplicationProvider
import com.example.ui.screens.DIGITAL_TASBIH_ROUND_SIZE
import com.example.ui.screens.DigitalFingerTasbihCounter
import com.example.ui.screens.DigitalTasbihCountKey
import com.example.ui.screens.DigitalTasbihCountPressKey
import com.example.ui.screens.DigitalTasbihLcdTextKey
import com.example.ui.screens.DigitalTasbihRoundsKey
import com.example.ui.screens.TASBIH_RESET_CONFIRMATION_AMHARIC
import com.example.ui.screens.advanceDigitalTasbih
import com.example.ui.screens.formatDigitalLcdDigits
import com.example.ui.screens.loadDigitalTasbihState
import com.example.ui.screens.saveDigitalTasbihState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w412dp-h915dp-xxhdpi")
class DigitalTasbihTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun lcdFormatsFourDigitsFrom0000To9999() {
        assertEquals("0000", formatDigitalLcdDigits(0))
        assertEquals("0001", formatDigitalLcdDigits(1))
        assertEquals("0009", formatDigitalLcdDigits(9))
        assertEquals("0032", formatDigitalLcdDigits(32))
        assertEquals("0033", formatDigitalLcdDigits(33))
        assertEquals("1234", formatDigitalLcdDigits(1234))
        assertEquals("9999", formatDigitalLcdDigits(9999))
        assertEquals("0000", formatDigitalLcdDigits(-5))
        assertEquals("9999", formatDigitalLcdDigits(15000))
    }

    @Test
    fun advanceIncrementsByOneAndCompletesRoundAt33() {
        var count = 0
        var rounds = 0

        for (step in 1..32) {
            val (next, completed) = advanceDigitalTasbih(count, rounds, DIGITAL_TASBIH_ROUND_SIZE)
            assertFalse("Step $step should not complete round", completed)
            assertEquals(step, next.currentCount)
            assertEquals(0, next.completedRounds)
            count = next.currentCount
            rounds = next.completedRounds
        }

        // 33rd press: round increments to 1 and main counter restarts at 0000
        val (round1, completed1) = advanceDigitalTasbih(count, rounds, DIGITAL_TASBIH_ROUND_SIZE)
        assertTrue("33rd press must complete round 1", completed1)
        assertEquals(0, round1.currentCount)
        assertEquals(1, round1.completedRounds)

        // Next press continues cleanly at 0001 while keeping completedRounds = 1
        val (afterWrap, completedAfter) = advanceDigitalTasbih(round1.currentCount, round1.completedRounds, DIGITAL_TASBIH_ROUND_SIZE)
        assertFalse(completedAfter)
        assertEquals(1, afterWrap.currentCount)
        assertEquals(1, afterWrap.completedRounds)
    }

    @Test
    fun countButtonTapsThroughTwoFullRoundsWithPressAnimation() {
        composeTestRule.mainClock.autoAdvance = false
        val countState = mutableIntStateOf(0)
        val roundsState = mutableIntStateOf(0)
        val flashToken = mutableIntStateOf(0)

        composeTestRule.setContent {
            val c by countState
            val r by roundsState
            val f by flashToken
            Box(modifier = Modifier.fillMaxSize()) {
                DigitalFingerTasbihCounter(
                    count = c,
                    completedRounds = r,
                    appLang = "am",
                    soundEnabled = false,
                    roundFlashToken = f,
                    onCountPress = {
                        val (next, completed) = advanceDigitalTasbih(countState.intValue, roundsState.intValue)
                        countState.intValue = next.currentCount
                        roundsState.intValue = next.completedRounds
                        if (completed) flashToken.intValue += 1
                    },
                    onResetPress = {},
                    modifier = Modifier.size(width = 320.dp, height = 520.dp)
                )
            }
        }

        composeTestRule.waitForIdle()
        val startNode = composeTestRule.onNodeWithTag("digital_tasbih_canvas").fetchSemanticsNode()
        assertEquals("0000", startNode.config[DigitalTasbihLcdTextKey])
        assertEquals(0, startNode.config[DigitalTasbihCountKey])
        assertEquals(0, startNode.config[DigitalTasbihRoundsKey])
        assertEquals(0f, startNode.config[DigitalTasbihCountPressKey], 0.001f)

        // Press 66 times = 2 full rounds of 33
        for (press in 1..66) {
            composeTestRule.onNodeWithTag("digital_tasbih_count_button").performClick()
            androidx.compose.runtime.snapshots.Snapshot.sendApplyNotifications()
            composeTestRule.mainClock.advanceTimeByFrame()
            composeTestRule.mainClock.advanceTimeBy(16L)
            composeTestRule.mainClock.advanceTimeByFrame()

            val expectedCount = press % 33
            val expectedRounds = press / 33
            val expectedLcd = formatDigitalLcdDigits(expectedCount)

            val activeNode = composeTestRule.onNodeWithTag("digital_tasbih_canvas").fetchSemanticsNode()
            assertEquals("Press #$press count mismatch", expectedCount, activeNode.config[DigitalTasbihCountKey])
            assertEquals("Press #$press rounds mismatch", expectedRounds, activeNode.config[DigitalTasbihRoundsKey])
            assertEquals("Press #$press LCD mismatch", expectedLcd, activeNode.config[DigitalTasbihLcdTextKey])
            assertTrue("Press #$press did not animate button press-in", activeNode.config[DigitalTasbihCountPressKey] > 0.1f)

            // Let press release spring settle cleanly
            composeTestRule.mainClock.advanceTimeBy(900L)
            composeTestRule.mainClock.advanceTimeByFrame()
            val settledNode = composeTestRule.onNodeWithTag("digital_tasbih_canvas").fetchSemanticsNode()
            assertEquals(0f, settledNode.config[DigitalTasbihCountPressKey], 0.03f)
        }
    }

    @Test
    fun resetButtonRequestsConfirmationInsteadOfImmediateLoss() {
        var resetDialogRequested = 0
        val countState = mutableIntStateOf(17)
        val roundsState = mutableIntStateOf(2)
        var resetConfirmed by mutableStateOf(false)

        composeTestRule.setContent {
            val c by countState
            val r by roundsState
            Box(modifier = Modifier.fillMaxSize()) {
                DigitalFingerTasbihCounter(
                    count = c,
                    completedRounds = r,
                    appLang = "am",
                    soundEnabled = false,
                    roundFlashToken = 0,
                    onCountPress = {},
                    onResetPress = {
                        resetDialogRequested += 1
                        if (resetConfirmed) {
                            countState.intValue = 0
                            roundsState.intValue = 0
                        }
                    },
                    modifier = Modifier.size(width = 320.dp, height = 520.dp)
                )
            }
        }

        // First press must only request confirmation — count & rounds MUST remain untouched!
        composeTestRule.onNodeWithTag("digital_tasbih_reset_button").performClick()
        composeTestRule.waitForIdle()
        assertEquals(1, resetDialogRequested)
        val intactNode = composeTestRule.onNodeWithTag("digital_tasbih_canvas").fetchSemanticsNode()
        assertEquals(17, intactNode.config[DigitalTasbihCountKey])
        assertEquals(2, intactNode.config[DigitalTasbihRoundsKey])
        assertEquals("0017", intactNode.config[DigitalTasbihLcdTextKey])
        assertEquals("ቆጠራው ይጥፋ?", TASBIH_RESET_CONFIRMATION_AMHARIC)
    }

    @Test
    fun offlinePersistenceSavesRestoresAndMigratesExistingCounts() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val prefs = context.getSharedPreferences("test_digital_tasbih_prefs", Context.MODE_PRIVATE)
        prefs.edit().clear().commit()

        // First load with no saved digital state migrates pre-existing Room total (45 -> round 1, count 12)
        val migrated = loadDigitalTasbihState(prefs, tasbihId = 1, fallbackRoomTotal = 45, roundSize = 33)
        assertEquals(12, migrated.currentCount)
        assertEquals(1, migrated.completedRounds)

        // Save count=29, rounds=4 and reload simulating app close & reopen offline
        saveDigitalTasbihState(prefs, tasbihId = 1, currentCount = 29, completedRounds = 4)
        val restored = loadDigitalTasbihState(prefs, tasbihId = 1, fallbackRoomTotal = 0, roundSize = 33)
        assertEquals(29, restored.currentCount)
        assertEquals(4, restored.completedRounds)

        // Independent Tasbih IDs do not overwrite each other
        saveDigitalTasbihState(prefs, tasbihId = 2, currentCount = 7, completedRounds = 1)
        val id1 = loadDigitalTasbihState(prefs, tasbihId = 1, fallbackRoomTotal = 0)
        val id2 = loadDigitalTasbihState(prefs, tasbihId = 2, fallbackRoomTotal = 0)
        assertEquals(29, id1.currentCount)
        assertEquals(4, id1.completedRounds)
        assertEquals(7, id2.currentCount)
        assertEquals(1, id2.completedRounds)
    }

    @Test
    fun buttonsMeetMinimumTouchTargetAndDisplayOnCompactScreens() {
        composeTestRule.setContent {
            Box(modifier = Modifier.size(width = 300.dp, height = 340.dp)) {
                DigitalFingerTasbihCounter(
                    count = 0,
                    completedRounds = 0,
                    appLang = "am",
                    soundEnabled = false,
                    roundFlashToken = 0,
                    onCountPress = {},
                    onResetPress = {},
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        composeTestRule.onNodeWithTag("digital_tasbih_device").assertIsDisplayed()
        composeTestRule.onNodeWithTag("digital_tasbih_count_button")
            .assertIsDisplayed()
            .assertWidthIsAtLeast(48.dp)
            .assertHeightIsAtLeast(48.dp)
        composeTestRule.onNodeWithTag("digital_tasbih_reset_button")
            .assertIsDisplayed()
            .assertWidthIsAtLeast(48.dp)
            .assertHeightIsAtLeast(48.dp)
    }
}
