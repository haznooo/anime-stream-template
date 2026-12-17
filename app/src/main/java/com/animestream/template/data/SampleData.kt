package com.animestream.template.data

import java.time.DayOfWeek

/**
 * Placeholder content so every screen has something to show.
 * Replace with data from your own backend or API.
 */
data class Show(
    val id: Int,
    val title: String,
    val subtitle: String,
    val genres: List<String>,
    val posterUrl: String? = null,
)

data class ScheduleEntry(val time: String, val show: Show, val episode: Int)

data class Post(val author: String, val timeAgo: String, val text: String, val likes: Int, val replies: Int)

data class Notification(val title: String, val body: String, val timeAgo: String, val unread: Boolean)

object SampleData {
    val shows = listOf(
        Show(1, "Starfall Academy", "Episode 12", listOf("Action", "Fantasy")),
        Show(2, "Blade of the Ninth Moon", "Episode 5", listOf("Action", "Drama")),
        Show(3, "Café Nebula", "Episode 8", listOf("Comedy", "Slice of Life")),
        Show(4, "Echoes of Tomorrow", "Episode 21", listOf("Sci-Fi", "Drama")),
        Show(5, "The Quiet Lantern", "Episode 3", listOf("Mystery")),
        Show(6, "Pocket Dragon Diaries", "Episode 17", listOf("Comedy", "Fantasy")),
        Show(7, "Iron Petal", "Episode 9", listOf("Mecha", "Action")),
        Show(8, "Midnight Rail", "Episode 1", listOf("Mystery", "Sci-Fi")),
        Show(9, "Summer at Hoshi Bay", "Episode 6", listOf("Romance", "Slice of Life")),
        Show(10, "Kings of the Court", "Episode 14", listOf("Sports")),
    )

    val genres = shows.flatMap { it.genres }.distinct().sorted()

    val featured = shows[3]
    val continueWatching = shows.take(4)
    val trending = shows.drop(3).take(5)
    val latest = shows.reversed().take(6)

    val schedule: Map<DayOfWeek, List<ScheduleEntry>> = DayOfWeek.values().toList().associateWith { day ->
        val offset = day.ordinal
        listOf(
            ScheduleEntry("17:30", shows[offset % shows.size], 4 + offset),
            ScheduleEntry("20:00", shows[(offset + 3) % shows.size], 10 + offset),
            ScheduleEntry("23:15", shows[(offset + 6) % shows.size], 1 + offset),
        )
    }

    val posts = listOf(
        Post("mika", "5m", "That ending of Echoes of Tomorrow ep 21... I need a minute.", 42, 12),
        Post("ren_k", "1h", "Watch party for Starfall Academy tonight at 20:00, who's in?", 18, 7),
        Post("yuzu", "3h", "Underrated pick: The Quiet Lantern. Slow start, worth it.", 27, 4),
        Post("taro", "1d", "Iron Petal's soundtrack is on repeat all week.", 63, 15),
    )

    val notifications = listOf(
        Notification("New episode", "Starfall Academy episode 12 is out now.", "10m", true),
        Notification("Reply", "ren_k replied to your post.", "1h", true),
        Notification("Reminder", "Midnight Rail premieres tomorrow at 23:15.", "5h", false),
        Notification("Welcome", "Thanks for joining! Set up your profile.", "2d", false),
    )
}
