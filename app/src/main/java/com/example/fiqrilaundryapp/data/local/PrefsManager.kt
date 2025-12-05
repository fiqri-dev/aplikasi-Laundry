package com.example.fiqrilaundryapp.data.local

import android.content.Context

class PrefsManager(context: Context) {

    private val prefs = context.getSharedPreferences("laundry_prefs", Context.MODE_PRIVATE)

    fun saveLastOrder(order: String) {
        prefs.edit().putString("last_order", order).apply()
    }

    fun getLastOrder(): String? {
        return prefs.getString("last_order", null)
    }
}
