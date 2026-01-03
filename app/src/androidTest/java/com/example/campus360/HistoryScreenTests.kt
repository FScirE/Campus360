package com.example.campus360

import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HistoryScreenTests {

    @get:Rule val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun historyScreen_load() {
        composeTestRule.onNodeWithText("History").performClick()
        composeTestRule.onNodeWithText("Previously Searched Paths").assertExists()
    }

    @Test
    fun historyScreen_fullWalk() {
        // walk
        composeTestRule.onNodeWithText("Library").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("Multisalen")
        composeTestRule.onNodeWithTag("searchField").performImeAction()

        repeat(5) {
            composeTestRule.onNodeWithContentDescription("Forward").performClick()
        }

        // verify
        composeTestRule.onNodeWithText("History").performClick()

        composeTestRule.onNodeWithText("Library" , useUnmergedTree = true).assertExists()
        composeTestRule.onNodeWithText("Multisalen" , useUnmergedTree = true).assertExists()
        composeTestRule.onAllNodes(hasText("Library") and hasText("Multisalen")).onFirst().performClick()
        composeTestRule.onNodeWithText("Step 1 of 6").assertExists()
    }
}
