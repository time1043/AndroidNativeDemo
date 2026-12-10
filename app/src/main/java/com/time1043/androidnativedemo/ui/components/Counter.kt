package com.time1043.androidnativedemo.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun Counter(
    count: Int,
    doubleCount: Int,
    onInc: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = "$count x 2 = $doubleCount")
        Button(onClick = onInc) { Text("Inc") }
    }
}

@Preview(showBackground = true)
@Composable
fun CounterPreview() {
    Counter(count = 3, doubleCount = 6, onInc = {})
}