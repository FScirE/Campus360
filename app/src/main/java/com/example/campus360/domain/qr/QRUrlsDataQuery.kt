package com.example.campus360.domain.qr

import com.example.campus360.data.QRUrlsData

object QRUrlsDataQuery {
    fun getAllQRUrls(): Map<String, String> {
        return QRUrlsData.getQRUrls()
    }

    fun getRoom(url: String): String? {
        return QRUrlsData.getQRUrls()[url]
    }

    fun getUrl(roomName: String): String? {
        return QRUrlsData.getQRUrls().filterValues { it.equals(roomName, ignoreCase = true) }.keys.firstOrNull()
    }
}