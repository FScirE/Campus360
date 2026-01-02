package com.example.campus360.domain.history

import android.content.Context
import com.example.campus360.data.History

object HistoryQuery {
    fun getHistory(context: Context): List<HistoryItem> {
        History.load(context)
        return History.getHistory()
    }

    fun addHistoryItem(context: Context, item: HistoryItem) {
        val newHistory = History.getHistory().plus(item)
        History.write(context, newHistory)
    }
}