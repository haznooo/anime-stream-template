package com.animestream.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.animestream.template.data.SettingsStore
import com.animestream.template.ui.AppRoot
import com.animestream.template.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val settings = SettingsStore(applicationContext)
        setContent {
            AppTheme(themeMode = settings.themeMode, dynamicColor = settings.dynamicColor) {
                AppRoot(settings)
            }
        }
    }
}
