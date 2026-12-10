package com.time1043.androidnativedemo.ui.screens

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun HomeScreen() {
    var count = 1

    Button(onClick = { count++ }) { Text("$count") }
}
