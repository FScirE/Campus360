package com.example.campus360

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeLeft
import androidx.compose.ui.test.swipeRight
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationScreenTests {

    @get:Rule val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        composeTestRule.onNodeWithText("Library").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("Multisalen")
        composeTestRule.onNodeWithTag("searchField").performImeAction()
    }

    // Nav arrows
    @Test
    fun navigationScreen_interactArrowForwardBack() {
        composeTestRule.onNodeWithContentDescription("Forward").performClick()
        composeTestRule.onNodeWithText("Step 2 of 6").assertExists()
        composeTestRule.onNodeWithContentDescription("Back").performClick()
        composeTestRule.onNodeWithText("Step 1 of 6").assertExists()
    }

    // Nav slide
    @Test
    fun navigationScreen_interactSwipeForwardBack() {
        composeTestRule.onNodeWithTag("nav" , useUnmergedTree = true ).performTouchInput { swipeLeft() }
        composeTestRule.onNodeWithText("Step 2 of 6").assertExists()
        composeTestRule.onNodeWithTag("nav" , useUnmergedTree = true).performTouchInput { swipeRight() }
        composeTestRule.onNodeWithText("Step 1 of 6").assertExists()
    }

    // Nav logic
    @Test
    fun navigationScreen_stepIsConnected() {
        composeTestRule.onNodeWithText("House J, floor 1" , substring = true).assertExists()
        composeTestRule.onNodeWithContentDescription("Forward").performClick()
        composeTestRule.onNodeWithText("House J, floor 1" , substring = true).assertExists()
        composeTestRule.onNodeWithText("House J, floor 2" , substring = true).assertExists()
    }

    @Test
    fun navigationScreen_endReached() {
        repeat(5) {
            composeTestRule.onNodeWithContentDescription("Forward").performClick()
        }
        composeTestRule.onNodeWithText("Step 6 of 6").assertExists()
        composeTestRule.onNodeWithText("You have reached your destination!" , useUnmergedTree = true).assertExists()
    }

    @Test
    fun navigationScreen_navBoundsBack() {
        composeTestRule.onNodeWithText("Step 1 of 6").assertExists()
        composeTestRule.onNodeWithContentDescription("Back").performClick()
        composeTestRule.onNodeWithContentDescription("Back").performClick()
        composeTestRule.onNodeWithText("Step 1 of 6").assertExists()
    }

    @Test
    fun navigationScreen_navBoundsForward() {
        repeat(8) {
            composeTestRule.onNodeWithContentDescription("Forward").performClick()
        }
        composeTestRule.onNodeWithText("Step 6 of 6").assertExists()
    }
}