package com.example.bobsburger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bobsburger.screens.CharacterScreen
import com.example.bobsburger.viewmodel.CharacterViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val viewModel: CharacterViewModel = viewModel()

            CharacterScreen(viewModel)
        }
    }
}