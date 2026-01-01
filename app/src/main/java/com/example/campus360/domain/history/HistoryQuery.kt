package com.example.campus360.domain.history

import com.example.campus360.data.History

object HistoryQuery {
    fun getHistory(): List<HistoryItem> {
        return History.getHistory()
    }

    fun addHistoryItem(item: HistoryItem) {
        val newHistory = History.getHistory().plus(item)
        History.write(newHistory)
    }
}