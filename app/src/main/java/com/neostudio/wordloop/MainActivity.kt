package com.neostudio.wordloop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.neostudio.wordloop.ui.WordLoopApp
import com.neostudio.wordloop.ui.theme.WordLoopTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WordLoopTheme {
                WordLoopApp()
            }
        }
    }
}
