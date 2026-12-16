package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.ui.DigiPetAppScreen
import com.example.ui.theme.DigiPetTheme
import com.example.viewmodel.DigiPetViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: DigiPetViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            DigiPetTheme {
                DigiPetAppScreen(viewModel = viewModel)
            }
        }
    }
}
