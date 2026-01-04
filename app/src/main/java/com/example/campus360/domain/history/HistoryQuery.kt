package com.example.campus360.domain.history

import android.content.Context
import androidx.compose.ui.platform.LocalContext
import com.example.campus360.data.History

object HistoryQuery {
    fun getHistory(): List<HistoryItem> {
        return History.getHistory()
    }

    fun addHistoryItem(context: Context, item: HistoryItem) {
        val history = History.getHistory().filter {
            !(it.fromLocation.equals(item.fromLocation, ignoreCase = true) &&
            it.toLocation.equals(item.toLocation, ignoreCase = true))
        } // No duplicates
        val newHistory = history.plus(item)
        History.setHistory(context, newHistory)
    }
}