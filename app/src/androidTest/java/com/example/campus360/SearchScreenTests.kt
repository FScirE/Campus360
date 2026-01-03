package com.example.campus360

import androidx.compose.ui.test.assert
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SearchScreenTests {

    @get:Rule val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun searchScreen_loads() {
        composeTestRule.onNodeWithText("Search for a room...").assertExists()
        composeTestRule.onNodeWithText("Popular Areas").assertExists()
    }

    // search specific

    @Test
    fun searchScreen_searchSuggestions() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("H")
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodes(hasTestTag("searchSuggestion_H320"), useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onAllNodes(hasTestTag("searchSuggestion_H320"), useUnmergedTree = true).onFirst().assertExists()
    }

    @Test
    fun searchScreen_searchSuggestionClick() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("G")
        composeTestRule.onAllNodes(hasTestTag("searchSuggestion_G312"), useUnmergedTree = true).onFirst().performClick()
        composeTestRule.onNodeWithTag("searchField" , useUnmergedTree = true).assert(hasText("G312" , substring = false))
    }

    @Test
    fun searchScreen_searchTextStays() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("G312")
        composeTestRule.onNodeWithTag("logo", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("searchField", useUnmergedTree = true).assert(hasText("G312" , substring = false))
    }

    @Test
    fun searchScreen_searchShowsWrong() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("Wrong")
        composeTestRule.onNodeWithTag("searchSuggestion_Wrong", useUnmergedTree = true).assertDoesNotExist()
    }

    @Test
    fun searchScreen_searchEnter() {
        composeTestRule.onNodeWithText("Search for a room...").performClick()
        composeTestRule.onNodeWithText("Search for a room...").performTextInput("Multisalen")
        composeTestRule.onNodeWithTag("searchField").performImeAction()
        composeTestRule.onNodeWithText("Where Are You?").assertExists()
        composeTestRule.onNodeWithText("Multisalen").assertExists()
    }

    // filter specific
    @Test
    fun searchScreen_filtersOpen() {
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithText("Select filters").assertExists()
    }

    @Test
    fun searchScreen_filtersCancel() {
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithText("Cancel").performClick()
        composeTestRule.onNodeWithText("Select filters").assertDoesNotExist()
    }

    @Test
    fun searchScreen_filtersType() {
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithTag("filterType", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("dropdownItem_Library", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithText("Confirm" , useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertExists()
    }

    @Test
    fun searchScreen_filtersHouse() {
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithTag("filterHouse", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("dropdownItem_G", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithText("Confirm" , useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertExists()
    }

    @Test
    fun searchScreen_filtersRoom() {
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithTag("filterFloor", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("dropdownItem_3", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithText("Confirm" , useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").assertExists()
    }

    @Test
    fun searchScreen_filtersClear() {
        composeTestRule.onNodeWithContentDescription("Filter").performClick()
        composeTestRule.onNodeWithTag("filterFloor", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithTag("dropdownItem_3", useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithText("Confirm" , useUnmergedTree = true).performClick()
        composeTestRule.onNodeWithContentDescription("Clear filters").performClick()
        composeTestRule.onNodeWithContentDescription("Filter").assertExists()
    }

    //Popular Areas

    @Test
    fun searchScreen_popularAreasNav() {
        composeTestRule.onNodeWithTag("popularRoom_Library").performClick()
        composeTestRule.onNodeWithText("Library").assertExists()
    }



}