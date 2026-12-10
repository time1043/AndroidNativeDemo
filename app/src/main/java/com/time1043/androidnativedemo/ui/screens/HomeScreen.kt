package com.time1043.androidnativedemo.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.time1043.androidnativedemo.ui.components.Counter
import com.time1043.androidnativedemo.ui.viewmodel.HomeUiState
import com.time1043.androidnativedemo.ui.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeContent(
        uiState = uiState,
        onInc = viewModel::increment
    )
}

@Composable
private fun HomeContent(
    uiState: HomeUiState,
    onInc: () -> Unit,
    modifier: Modifier = Modifier
) {
    Counter(
        count = uiState.count,
        doubleCount = uiState.doubleCount,
        onInc = onInc,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun HomeContentPreview() {
    HomeContent(
        uiState = HomeUiState(count = 3),
        onInc = {}
    )
}
