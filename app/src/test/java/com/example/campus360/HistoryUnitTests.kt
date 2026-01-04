package com.example.campus360

import android.content.Context
import com.example.campus360.data.History
import com.example.campus360.domain.history.HistoryItem
import com.example.campus360.domain.history.HistoryQuery
import com.example.campus360.ui.screens.HistoryScreen
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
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
        HistoryItem("Library", "Multisalen", "2m 15s"),
        HistoryItem("G321", "Student Cafeteria", "2m 30s"),
        HistoryItem("J1270", "Ericsson Space Lab", "1m 15s"),
        HistoryItem("Outside", "G323", "1m 15s"),
        HistoryItem("G312", "G323", "")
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
/*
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
*/
    @Test
    fun test_getHistory() {
        val result = HistoryQuery.getHistory()
        assertEquals(mockHistoryList, result)
    }

    @Test
    fun test_addHistoryItem() {
        val mockContext = mockk<Context>()
        val newHistoryItem = HistoryItem("G312", "J1270", "3m 45s")

        HistoryQuery.addHistoryItem(mockContext , newHistoryItem)
        verify { History.setHistory(any(), match { list ->
            list.size == 6
        }) }
    }

    @Test
    fun test_addDuplicateHistoryItem() {
        val mockContext = mockk<Context>()
        val duplicateHistoryItem = HistoryItem("G321", "Student Cafeteria", "2m 30s")

        HistoryQuery.addHistoryItem(mockContext , duplicateHistoryItem)
        verify { History.setHistory(mockContext , match {list ->
            list.size == 5
        })}
    }

    @Test
    fun test_addHistoryItemEmptyTime() {
        val mockContext = mockk<Context>()
        val newHistoryItem = HistoryItem("H320", "H321", "")

        HistoryQuery.addHistoryItem(mockContext , newHistoryItem)
        verify { History.setHistory(mockContext, match { list ->
            list.size == 6
        }) }
    }
}