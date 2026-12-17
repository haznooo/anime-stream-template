package com.animestream.template.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.animestream.template.data.SampleData
import com.animestream.template.ui.components.Poster
import com.animestream.template.ui.components.ShowRow

@Composable
fun HomeScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { FeaturedCard() }
        item { ShowRow("Continue watching", SampleData.continueWatching) }
        item { ShowRow("Trending now", SampleData.trending) }
        item { ShowRow("Latest episodes", SampleData.latest) }
    }
}

@Composable
private fun FeaturedCard() {
    val show = SampleData.featured
    ElevatedCard(Modifier.padding(horizontal = 16.dp).fillMaxWidth()) {
        Box {
            Poster(show, Modifier.fillMaxWidth().height(200.dp))
        }
        Column(Modifier.padding(16.dp)) {
            Text("Featured", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Text(show.title, style = MaterialTheme.typography.headlineSmall)
            Text(
                show.genres.joinToString(" · "),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { /* TODO: open player */ }) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("Watch")
                }
                OutlinedButton(onClick = { /* TODO: add to list */ }) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("My list")
                }
            }
        }
    }
}
