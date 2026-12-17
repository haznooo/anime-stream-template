package com.animestream.template.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.animestream.template.data.SampleData
import com.animestream.template.ui.components.Poster
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun ScheduleScreen() {
    val days = DayOfWeek.values().toList()
    var selected by rememberSaveable { mutableIntStateOf(LocalDate.now().dayOfWeek.ordinal) }
    val entries = SampleData.schedule[days[selected]].orEmpty()

    Column(Modifier.fillMaxSize()) {
        ScrollableTabRow(selectedTabIndex = selected, edgePadding = 16.dp) {
            days.forEachIndexed { index, day ->
                Tab(
                    selected = index == selected,
                    onClick = { selected = index },
                    text = { Text(day.getDisplayName(TextStyle.SHORT, Locale.getDefault())) },
                )
            }
        }
        LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
            items(entries) { entry ->
                ListItem(
                    overlineContent = { Text(entry.time, color = MaterialTheme.colorScheme.primary) },
                    headlineContent = { Text(entry.show.title) },
                    supportingContent = { Text("Episode ${entry.episode}") },
                    leadingContent = { Poster(entry.show, Modifier.size(width = 48.dp, height = 72.dp)) },
                    trailingContent = {
                        IconButton(onClick = { /* TODO: set a reminder */ }) {
                            Icon(Icons.Outlined.NotificationsNone, contentDescription = "Remind me")
                        }
                    },
                )
            }
        }
    }
}
