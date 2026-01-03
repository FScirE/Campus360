package com.example.campus360

import com.example.campus360.data.History
import com.example.campus360.domain.history.HistoryItem
import com.example.campus360.ui.screens.HistoryScreen
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockkObject
import io.mockk.unmockkObject
import io.mockk.verify
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

class HistoryUnitTests {
    val mockHistoryList = listOf<HistoryItem>(
        // mock items
    )

    @Before
    fun beforeTests() {
        mockkObject(History)
        every { History.getHistory() } returns mockHistoryList
        every { History.setHistory(any(), any()) } just Runs
    }

    @After
    fun afterTests() {
        unmockkObject(History)
    }

    @Test
    fun test() {
        // how to see sethistory was called correctly
        verify {
            History.setHistory(
                any(),
                match { list ->
                    true
                }
            )
        }
    }
}