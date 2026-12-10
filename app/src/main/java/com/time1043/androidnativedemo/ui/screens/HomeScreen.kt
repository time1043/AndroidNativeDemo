package com.time1043.androidnativedemo.ui.screens

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue

@Composable
fun HomeScreen() {
    var count by mutableIntStateOf(1) // re-initialized every time the UI updates / recomposes
    println("App recomposed, count is: $count") // always 1

    Button(onClick = { count++ }) { Text("${count}") }
}
