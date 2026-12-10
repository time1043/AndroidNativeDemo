package com.time1043.androidnativedemo.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {
    var count by mutableIntStateOf(1)
        private set // read-only for outside

    val doubleCount: Int get() = count * 2

    fun increment() {
        count++
    }
}
