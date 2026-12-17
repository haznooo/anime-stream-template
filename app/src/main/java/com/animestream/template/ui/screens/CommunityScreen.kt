package com.animestream.template.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.animestream.template.data.Post
import com.animestream.template.data.SampleData
import com.animestream.template.ui.components.Avatar

@Composable
fun CommunityScreen() {
    Box(Modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(SampleData.posts) { PostCard(it) }
        }
        ExtendedFloatingActionButton(
            onClick = { /* TODO: new post */ },
            icon = { Icon(Icons.Filled.Edit, contentDescription = null) },
            text = { Text("New post") },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
        )
    }
}

@Composable
private fun PostCard(post: Post) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Avatar(post.author)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(post.author, style = MaterialTheme.typography.titleSmall)
                    Text(
                        post.timeAgo,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Text(post.text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(vertical = 12.dp))
            Row {
                TextButton(onClick = { /* TODO: like */ }) {
                    Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Like")
                    Spacer(Modifier.width(6.dp))
                    Text("${post.likes}")
                }
                TextButton(onClick = { /* TODO: open replies */ }) {
                    Icon(Icons.Outlined.ChatBubbleOutline, contentDescription = "Replies")
                    Spacer(Modifier.width(6.dp))
                    Text("${post.replies}")
                }
            }
        }
    }
}
