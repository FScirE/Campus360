package com.example.campus360

import androidx.compose.ui.test.assert
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiSelector
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class SetRoomScreenTests {

    @get:Rule val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        composeTestRule.onNodeWithText("Library").performClick()
    }

    // search specific (start Library)
    @Test
    fun setRoomScreen_searchSuggestions() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("H")

        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodes(hasTestTag("searchSuggestion_H320"), useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty()
        }

        composeTestRule.onAllNodes(hasTestTag("searchSuggestion_H320"), useUnmergedTree = true).onFirst().assertExists()
    }

    @Test
    fun setRoomScreen_searchSuggestionClick() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("G")
        composeTestRule.onAllNodes(hasTestTag("searchSuggestion_G312"), useUnmergedTree = true).onFirst().performClick()
        composeTestRule.onNodeWithTag("searchField" , useUnmergedTree = true).assert(hasText("G312" , substring = false))
    }

    @Test
    fun setRoomScreen_searchTextStays() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("G312")
        composeTestRule.onNodeWithText("Library").performClick()
        composeTestRule.onNodeWithTag("searchField", useUnmergedTree = true).assert(hasText("G312" , substring = false))
    }

    @Test
    fun setRoomScreen_searchShowsWrong() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("Wrong")
        composeTestRule.onNodeWithTag("searchSuggestion_Wrong", useUnmergedTree = true).assertDoesNotExist()
    }

    @Test
    fun setRoomScreen_searchEnter() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("Multisalen")
        composeTestRule.onNodeWithTag("searchField").performImeAction()
        composeTestRule.onNodeWithText("Library").assertExists()
        composeTestRule.onNodeWithText("Multisalen").assertExists()
    }
    /* Add Later
    @Test
    fun setRoomScreen_searchNotDuplicate() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("Library")
        composeTestRule.onNodeWithTag("searchSuggestion_Library" , useUnmergedTree = true).assertDoesNotExist()
    }
    */

    // filter
    @Test
    fun setRoomScreen_filters() {
        // open
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithText("Select filters").assertExists()

        // filters type
        composeTestRule.onNodeWithTag("filterType", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("dropdownItem_Library", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithText("Confirm" , useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertExists()

        // clear filter
        composeTestRule.onNodeWithContentDescription("Clear filters").performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertDoesNotExist()

        // filters house
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithTag("filterHouse", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("dropdownItem_G", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithText("Confirm" , useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertExists()

        // clear filter
        composeTestRule.onNodeWithContentDescription("Clear filters").performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertDoesNotExist()

        // filters floor
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithTag("filterFloor", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("dropdownItem_3", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithText("Confirm" , useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertExists()

        // clear filter
        composeTestRule.onNodeWithContentDescription("Clear filters").performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertDoesNotExist()

        // filters cancel
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithText("Cancel").performClick()
        composeTestRule.onNodeWithText("Select filters").assertDoesNotExist()

    }

    // Qr scanner (very flimsy test)

    @Test
    fun setRoomScreen_qrScannerPermission() {
        composeTestRule.onNodeWithText("Scan QR Code").performClick()

        // check for permission dialog
        val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        val acceptButton = device.findObjects(By.clickable(true)).first()
        acceptButton.click()

        // cancel
        composeTestRule.onNodeWithText("Cancel").assertExists()
        composeTestRule.onNodeWithText("Cancel").performClick()
        composeTestRule.onNodeWithText("Where are you?").assertExists()

        // does not ask second time
        composeTestRule.onNodeWithText("Scan QR Code").performClick()
        composeTestRule.onNodeWithText("Cancel").assertExists()
    }
}
