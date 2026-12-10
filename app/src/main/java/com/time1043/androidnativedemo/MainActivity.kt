package com.time1043.androidnativedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.time1043.androidnativedemo.ui.screens.HomeScreen
import com.time1043.androidnativedemo.ui.theme.AndroidNativeDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidNativeDemoTheme {
                HomeScreen()
            }
        }
    }
}
