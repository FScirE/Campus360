package com.example.campus360.data

import com.example.campus360.domain.history.HistoryItem

object History {
    private var history = mutableListOf<HistoryItem>()

    fun load() {
        // ADD: Read history from local storage file
    }

    fun write(newHistory: List<HistoryItem>) {
        history = newHistory.toMutableList()

        // ADD: Write to local storage file
    }

    fun getHistory(): List<HistoryItem> {
        return history.toList()
    }
}