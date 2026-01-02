package com.example.campus360

import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.isNotDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*
import org.junit.Rule

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class MainActivityTests {

    @get:Rule val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun useAppContext() {
        // Context of the app under test.
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.example.campus360", appContext.packageName)
    }

    // Check if search loads
    @Test
    fun startIsLoaded() {
        composeTestRule.onNodeWithText("Search for a room...").assertExists()
    }

    // Checks if top bar title is hidden when on home screen, and shown when not
    @Test
    fun topBarTitleHide() {
        assert(composeTestRule.onNodeWithTag("topTitle").isNotDisplayed())
        composeTestRule.onNodeWithText("Overview").performClick()
        assert(composeTestRule.onNodeWithTag("topTitle").isDisplayed())
    }

    // Nav
    @Test
    fun bottomNav_overviewNav() {
        composeTestRule.onNodeWithText("Overview").performClick()
        composeTestRule.onNodeWithText("Select a building to see its rooms").assertExists()
    }

    @Test
    fun bottomNav_returnHomeNav() {
        composeTestRule.onNodeWithText("Overview").performClick()
        composeTestRule.onNodeWithText("Home").performClick()
        composeTestRule.onNodeWithText("Search for a room...").assertExists()
    }

    @Test
    fun bottomNav_historyNav() {
        composeTestRule.onNodeWithText("History").performClick()
        composeTestRule.onNodeWithText("Previously Searched Paths").assertExists()
    }

    @Test
    fun topNav_back() {
        composeTestRule.onNodeWithText("Overview").performClick()
        composeTestRule.onNodeWithTag("topBack").performClick()
        composeTestRule.onNodeWithText("Search for a room...").assertExists()
    }

}
