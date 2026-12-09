package com.glucare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import com.glucare.navigation.AppNavigation
import com.glucare.ui.theme.GlucoGuideLogInTheme
import com.glucare.ui.screens.GluCareDataStore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = GluCareDataStore(this)
        setContent {
            val size by store.textSize.collectAsState(initial = "Medium")
            val contrast by store.highContrast.collectAsState(initial = false)
            val buttons by store.largeButtons.collectAsState(initial = true)
            val voice by store.voiceAssistance.collectAsState(initial = false)
            val density = LocalDensity.current
            val factor = when(size) { "Small" -> 0.85f; "Large" -> 1.25f; else -> 1f }
            CompositionLocalProvider(LocalDensity provides Density(density.density, density.fontScale * factor), LocalArabic provides false, LocalLayoutDirection provides LayoutDirection.Ltr, LocalLargeButtons provides buttons, LocalHighContrast provides contrast) {
                GlucoGuideLogInTheme { SpeechProvider(voice, false) { AppNavigation() } }
            }
        }
    }
}
val LocalLargeButtons = compositionLocalOf { true }
val LocalHighContrast = compositionLocalOf { false }
