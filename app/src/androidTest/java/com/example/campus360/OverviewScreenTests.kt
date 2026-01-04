package com.example.campus360

import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class OverviewScreenTests {

    @get:Rule val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        composeTestRule.onNodeWithText("Overview").performClick()
    }

    @Test
    fun overviewScreen_interactPresent() {
        composeTestRule.onNodeWithTag("buildingButton_J").assertExists()
        composeTestRule.onNodeWithTag("buildingButton_H").assertExists()
        composeTestRule.onNodeWithTag("buildingButton_G").assertExists()
    }

    // icons

    @Test
    fun overviewScreen_interactJ() {
        composeTestRule.onNodeWithTag("buildingButton_J").performClick()
        composeTestRule.onNodeWithContentDescription(("POI")).assertExists()
    }

    @Test
    fun overviewScreen_interactH() {
        composeTestRule.onNodeWithTag("buildingButton_H").performClick()
        composeTestRule.onNodeWithContentDescription(("POI")).assertExists()
    }

    // item cards

    @Test
    fun overviewScreen_interactJ_cards() {
        composeTestRule.onNodeWithTag("buildingButton_J").performClick()
        composeTestRule.onAllNodes(hasTestTag("overviewRoom_" ) , useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty()
    }

    @Test
    fun overviewScreen_interactH_cards() {
        composeTestRule.onNodeWithTag("buildingButton_H").performClick()
        composeTestRule.onAllNodes(hasTestTag("overviewRoom_" ) , useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty()
    }

    @Test
    fun overviewScreen_interactG_cards() {
        composeTestRule.onNodeWithTag("buildingButton_G").performClick()
        composeTestRule.onAllNodes(hasTestTag("overviewRoom_" ) , useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty()
    }
}