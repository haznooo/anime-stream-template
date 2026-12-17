package com.animestream.template.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import com.animestream.template.data.SampleData

@Composable
fun NotificationsScreen() {
    LazyColumn {
        items(SampleData.notifications) { n ->
            ListItem(
                overlineContent = { Text(n.title) },
                headlineContent = { Text(n.body) },
                supportingContent = { Text(n.timeAgo) },
                trailingContent = {
                    if (n.unread) {
                        Icon(
                            Icons.Filled.Circle,
                            contentDescription = "Unread",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(10.dp),
                        )
                    }
                },
            )
        }
    }
}
