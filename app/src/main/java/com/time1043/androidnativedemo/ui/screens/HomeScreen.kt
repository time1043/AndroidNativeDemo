package com.time1043.androidnativedemo.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.time1043.androidnativedemo.ui.components.Counter

@Composable
fun HomeScreen() {
    var count by rememberSaveable { mutableIntStateOf(1) }

    fun handleIncrement() {
        count++
    }

    Counter(
        count = count,
        onInc = ::handleIncrement
    )
}
