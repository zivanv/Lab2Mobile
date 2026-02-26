package com.example.lab2_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.lab2_mobile.ui.ArtSpaceScreen
import com.example.lab2_mobile.ui.theme.Lab2_mobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab2_mobileTheme() {
                ArtSpaceScreen()
            }
        }
    }
}