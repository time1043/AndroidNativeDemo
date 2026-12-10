package com.time1043.androidnativedemo.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

// Stateless
// does not depend on remember / ViewModel
// via props / callback

// State flows down (Props)
// Events flow up (Callback)

@Composable
fun Counter(
    count: Int,
    onInc: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit = {}
) {
    val doubleCount = count * 2

    Column(modifier = modifier) {
        Text(text = "$count x 2 = $doubleCount")
        Button(onClick = onInc) { Text("Inc") }
        content()
    }
}

@Preview(showBackground = true)
@Composable
fun CounterPreview() {
    Counter(count = 3, onInc = {})
}

@Preview(showBackground = true)
@Composable
fun CounterWithChildrenPreview() {
    Counter(count = 3, onInc = {}) {
        Text("hi")
    }
}

