package com.example.campus360

import com.example.campus360.data.QRUrlsData
import com.example.campus360.domain.qr.QRUrlsDataQuery
import io.mockk.every
import io.mockk.mockkObject
import io.mockk.unmockkObject
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

class QRUrlsDataUnitTests {
    val mockQRUrls = mapOf(
        "https://bthschedule.ai/h321/" to "H321",
        "https://bthschedule.ai/g322/" to "G322",
        "https://bthschedule.ai/j1620/" to "J1620",
        "https://bthschedule.ai/j1630/" to "J1630",
        "https://bthschedule.ai/j1640/" to "J1640",
    )

    @Before
    fun beforeTests() {
        mockkObject(QRUrlsData)
        every { QRUrlsData.getQRUrls() } returns mockQRUrls
    }

    @After
    fun afterTests() {
        unmockkObject(QRUrlsData)
    }

    // Test QRUrlsDataQuery

    @Test
    fun test_getAllQRUrls() {
        val result = QRUrlsDataQuery.getAllQRUrls()
        assertEquals(mockQRUrls, result)
    }

    @Test
    fun test_getRoom() {
        val result = QRUrlsDataQuery.getRoom(mockQRUrls.keys.first())
        assertEquals("H321", result)

        // Try to get room name that does not exist in map
        val resultNotExists = QRUrlsDataQuery.getRoom("https://thisdoesnotexist.gov/")
        assertEquals(null, resultNotExists)
    }

    @Test
    fun test_getUrl() {
        val result = QRUrlsDataQuery.getUrl("j1630") // Case insensitive
        assertEquals(mockQRUrls.keys.elementAt(3), result)

        // Try to get url for room that does not exist in map
        val resultNotExists = QRUrlsDataQuery.getUrl("H555")
        assertEquals(null, resultNotExists)
    }
}
