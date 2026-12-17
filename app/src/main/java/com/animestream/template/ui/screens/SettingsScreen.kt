package com.animestream.template.ui.screens

import android.os.Build
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.animestream.template.AppConfig
import com.animestream.template.BuildConfig
import com.animestream.template.data.SettingsStore
import com.animestream.template.data.ThemeMode

@Composable
fun SettingsScreen(settings: SettingsStore) {
    val supportsDynamic = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        SectionHeader("Appearance")
        ThemeMode.entries.forEach { mode ->
            ListItem(
                headlineContent = { Text(mode.label) },
                leadingContent = { RadioButton(selected = settings.themeMode == mode, onClick = null) },
                modifier = Modifier.selectable(
                    selected = settings.themeMode == mode,
                    onClick = { settings.updateThemeMode(mode) },
                    role = Role.RadioButton,
                ),
            )
        }
        ListItem(
            headlineContent = { Text("Material You colors") },
            supportingContent = {
                Text(if (supportsDynamic) "Match colors to your wallpaper" else "Needs Android 12 or newer")
            },
            trailingContent = {
                Switch(
                    checked = settings.dynamicColor && supportsDynamic,
                    onCheckedChange = settings::updateDynamicColor,
                    enabled = supportsDynamic,
                )
            },
        )

        HorizontalDivider(Modifier.padding(vertical = 8.dp))
        SectionHeader("Playback")
        ListItem(
            headlineContent = { Text("Autoplay next episode") },
            trailingContent = {
                Switch(checked = settings.autoplayNext, onCheckedChange = settings::updateAutoplayNext)
            },
        )

        HorizontalDivider(Modifier.padding(vertical = 8.dp))
        SectionHeader("About")
        ListItem(headlineContent = { Text("Version") }, supportingContent = { Text(BuildConfig.VERSION_NAME) })
        ListItem(headlineContent = { Text("Website") }, supportingContent = { Text(AppConfig.SITE_URL) })
    }
}

@Composable
private fun SectionHeader(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 4.dp),
    )
}
